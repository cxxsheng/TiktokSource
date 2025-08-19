package com.huawei.searchabilitymanager.client;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SharedMemory;
import android.system.ErrnoException;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.nb.searchmanager.client.connect.ServiceConnectCallback;
import com.huawei.nb.searchmanager.client.exception.SearchResult;
import com.huawei.nb.searchmanager.client.model.IndexData;
import com.huawei.nb.searchmanager.client.model.IndexForm;
import com.huawei.nb.searchmanager.client.model.SearchableEntity;
import com.huawei.nb.searchmanager.utils.SharedMemoryHelper;
import com.huawei.nb.searchmanager.utils.logger.DSLog;
import com.huawei.searchabilitymanager.client.connect.AbilityConnectionListener;
import com.huawei.searchabilitymanager.client.connect.RemoteServiceConnection;
import com.huawei.searchabilitymanager.client.model.SearchableItemAttributeSet;
import com.huawei.searchservice.service.IHOSPSearchServiceCall;
import java.nio.BufferOverflowException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class SearchServiceAbility implements ISearchClient {
    public String contentType;
    public final Context mContext;
    public String pkgName;
    public final RemoteServiceConnection searchConnection;
    public AbilityConnectionListener abilityConnectionListener = new AbilityConnectionListener();
    public final String DEFAULT_GROUP = "defaultGroup";
    public final String DONATION_DEFAULT_PACKAGE = "thirdDonationApp";
    public volatile ServiceConnectCallback connectCallback = null;
    public volatile IHOSPSearchServiceCall searchService = null;
    public final Object lock = new Object();
    public IBinder clientDeathBinder = new Binder();
    public boolean isSupportDonationV2 = isSupportDonationV2();

    public static int getApiVersion() {
        return 1;
    }

    public static String getApiVersionName() {
        return "12.0.2";
    }

    public boolean hasConnected() {
        if (this.searchService != null) {
            return true;
        }
        return false;
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public boolean deleteAll() {
        if (!this.isSupportDonationV2) {
            if (clearIndex("defaultGroup", this.pkgName) != 1) {
                return false;
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.pkgName);
        if (deleteByTerm("defaultGroup", "thirdDonationApp", "pkgName", arrayList).size() != 0) {
            return false;
        }
        return true;
    }

    private boolean isSupportDonationV2() {
        PackageManager packageManager = this.mContext.getPackageManager();
        if (packageManager == null) {
            DSLog.et("SearchServiceAbility", "package manager is null", new Object[0]);
            return false;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, "com.huawei.searchservice", 1048576);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                DSLog.et("SearchServiceAbility", "pkgInfo is null for com.huawei.searchservice", new Object[0]);
                return false;
            }
            long j = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get HwSearchService package versioncode:");
            sb.append(j);
            DSLog.it("SearchServiceAbility", StringBuilderCache.release(sb), new Object[0]);
            if (j < 130001204) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isSupportDonationV2 throws NameNotFoundException for ");
            sb2.append(e.getMessage());
            DSLog.et("SearchServiceAbility", StringBuilderCache.release(sb2), new Object[0]);
            return false;
        }
    }

    public boolean disconnect() {
        synchronized (this.lock) {
            if (this.searchService != null) {
                try {
                    this.searchService.unRegisterClientDeathBinder(this.clientDeathBinder, this.mContext.getPackageName());
                } catch (RemoteException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unRegisterClientDeathBinder RemoteException: ");
                    sb.append(e.getMessage());
                    DSLog.et("SearchServiceAbility", StringBuilderCache.release(sb), new Object[0]);
                }
                this.searchConnection.close();
                this.searchService = null;
                DSLog.it("SearchServiceAbility", "succeed close search service connection.", new Object[0]);
                invokeConnectCallback(false);
            } else {
                DSLog.it("SearchServiceAbility", "search service connection has been closed already.", new Object[0]);
            }
        }
        return true;
    }

    public List<IndexForm> initWithItemContentType(String str) {
        this.contentType = str;
        return SearchableItemAttributeSet.getCommonIndexForm();
    }

    private void invokeConnectCallback(boolean z) {
        if (z) {
            if (this.connectCallback != null) {
                this.connectCallback.onConnect();
            }
        } else {
            if (this.connectCallback == null) {
                return;
            }
            this.connectCallback.onDisconnect();
        }
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public List<IndexData> delete(List<IndexData> list) {
        if (this.isSupportDonationV2) {
            return delete("defaultGroup", "thirdDonationApp", list);
        }
        return delete("defaultGroup", this.pkgName, list);
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public boolean deleteById(String str) {
        if (this.isSupportDonationV2) {
            return deleteById("defaultGroup", "thirdDonationApp", str);
        }
        return deleteById("defaultGroup", this.pkgName, str);
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public List<IndexData> insert(List<IndexData> list) {
        if (this.isSupportDonationV2) {
            return insert("defaultGroup", "thirdDonationApp", list);
        }
        return insert("defaultGroup", this.pkgName, list);
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public List<IndexData> update(List<IndexData> list) {
        if (this.isSupportDonationV2) {
            return update("defaultGroup", "thirdDonationApp", list);
        }
        return update("defaultGroup", this.pkgName, list);
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public int clearIndexForm(String str) {
        this.searchService = this.abilityConnectionListener.getSearchService();
        if (this.searchService == null) {
            DSLog.et("SearchServiceAbility", "Failed to clearIndexForm, error: searchService is null.", new Object[0]);
            return 0;
        }
        try {
            return this.searchService.clearIndexForm(str, this.mContext.getPackageName());
        } catch (RemoteException e) {
            DSLog.et("SearchServiceAbility", "Failed to clearIndexForm, errMsg: %s", new Object[]{e.getMessage()});
            return 0;
        }
    }

    public boolean connect(ServiceConnectCallback serviceConnectCallback) {
        synchronized (this.lock) {
            this.connectCallback = serviceConnectCallback;
            if (this.searchService != null) {
                invokeConnectCallback(true);
                return true;
            }
            this.abilityConnectionListener.setConnectCallback(this.connectCallback);
            this.abilityConnectionListener.setClientDeathBinder(this.clientDeathBinder);
            this.abilityConnectionListener.setContext(this.mContext);
            boolean zOpen = this.searchConnection.open(this.abilityConnectionListener);
            if (!zOpen) {
                DSLog.et("SearchServiceAbility", "Failed to open search service connection.", new Object[0]);
            }
            return zOpen;
        }
    }

    public List<IndexForm> getIndexForm(String str) {
        this.searchService = this.abilityConnectionListener.getSearchService();
        if (this.searchService == null) {
            DSLog.et("SearchServiceAbility", "Failed to getIndexForm, error: searchService is null.", new Object[0]);
            return null;
        }
        try {
            return this.searchService.getIndexForm(str, this.mContext.getPackageName());
        } catch (RemoteException e) {
            DSLog.et("SearchServiceAbility", "Failed to getIndexForm, errMsg: %s", new Object[]{e.getMessage()});
            return null;
        }
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public int getIndexFormVersion(String str) {
        this.searchService = this.abilityConnectionListener.getSearchService();
        if (this.searchService == null) {
            DSLog.et("SearchServiceAbility", "Failed to getIndexFormVersion, error: searchService is null.", new Object[0]);
            return -1;
        }
        try {
            return this.searchService.getIndexFormVersion(str, this.mContext.getPackageName());
        } catch (RemoteException e) {
            DSLog.et("SearchServiceAbility", "Failed to getIndexFormVersion, errMsg: %s", new Object[]{e.getMessage()});
            return -1;
        }
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public SearchResult setSearchableEntity(SearchableEntity searchableEntity) {
        this.searchService = this.abilityConnectionListener.getSearchService();
        if (this.searchService == null) {
            DSLog.et("SearchServiceAbility", "Failed to setSearchableEntity, error: searchService is null", new Object[0]);
            return SearchResult.SERVICE_NOT_CONNECT;
        }
        try {
            return SearchResult.getSearchResult(this.searchService.setSearchableEntity(searchableEntity, this.mContext.getPackageName()));
        } catch (RemoteException e) {
            DSLog.et("SearchServiceAbility", "Failed to setSearchableEntity, errMsg: %s", new Object[]{e.getMessage()});
            return SearchResult.IPC_EXCEPTION;
        }
    }

    public SearchServiceAbility(Context context) {
        this.searchConnection = new RemoteServiceConnection(context, "com.huawei.searchservice", "com.huawei.searchservice.service.SearchService");
        this.mContext = context;
        this.pkgName = context.getPackageName();
        DSLog.init("HwSearchService: Client", 1);
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public int initDonationEnv(String str) {
        if (TextUtils.isEmpty(str)) {
            DSLog.et("SearchServiceAbility", "Failed to initDonationEnv, contentType is empty", new Object[0]);
            return 0;
        }
        List<IndexForm> listInitWithItemContentType = initWithItemContentType(str);
        if (!this.isSupportDonationV2) {
            if (getIndexFormVersion(this.pkgName) < 0) {
                if (setIndexForm(this.pkgName, 1, listInitWithItemContentType) == 1) {
                    DSLog.i("SearchServiceAbility", new Object[]{"searchServiceAbility.initDonationEnv SUCCESS"});
                } else {
                    DSLog.i("SearchServiceAbility", new Object[]{"searchServiceAbility.initDonationEnv FAIL"});
                    return 0;
                }
            }
            DSLog.et("SearchServiceAbility", "success to initDonationEnv", new Object[0]);
            return 1;
        }
        int indexForm = setIndexForm("thirdDonationApp", 1, listInitWithItemContentType);
        if (indexForm <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to initDonationEnv, error: ");
            sb.append(indexForm);
            DSLog.et("SearchServiceAbility", StringBuilderCache.release(sb), new Object[0]);
            return indexForm;
        }
        DSLog.et("SearchServiceAbility", "success to initDonationEnv", new Object[0]);
        return 1;
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public boolean deleteByGroupId(String str, String str2) {
        if (clearIndex(str2, str) == 1) {
            return true;
        }
        return false;
    }

    public SearchableItemAttributeSet initWithUniqueIdentifier(String str, String str2) {
        SearchableItemAttributeSet searchableItemAttributeSet = new SearchableItemAttributeSet(this.contentType, this.pkgName);
        searchableItemAttributeSet.setUniqueIdentifier(str);
        searchableItemAttributeSet.setGroupId(str2);
        return searchableItemAttributeSet;
    }

    private int clearIndex(String str, String str2) {
        this.searchService = this.abilityConnectionListener.getSearchService();
        if (this.searchService == null) {
            DSLog.et("SearchServiceAbility", "Failed to clear index, error: searchService is null", new Object[0]);
            return 0;
        }
        try {
            return this.searchService.clearIndex(str, str2, null, this.mContext.getPackageName());
        } catch (RemoteException e) {
            DSLog.et("SearchServiceAbility", "Failed to clear index, errMsg: %s", new Object[]{e.getMessage()});
            return 0;
        }
    }

    public SearchResult setSearchableInfo(String str, String str2) {
        this.searchService = this.abilityConnectionListener.getSearchService();
        if (this.searchService == null) {
            DSLog.et("SearchServiceAbility", "Failed to setSearchableEntity, error: searchService is null", new Object[0]);
            return SearchResult.SERVICE_NOT_CONNECT;
        }
        try {
            return SearchResult.getSearchResult(this.searchService.setSearchableEntity(new SearchableEntity(str, "", "", "", str2, true, 1, ProfileManager.VERSION), this.mContext.getPackageName()));
        } catch (RemoteException e) {
            DSLog.et("SearchServiceAbility", "Failed to setSearchableEntity, errMsg: %s", new Object[]{e.getMessage()});
            return SearchResult.IPC_EXCEPTION;
        }
    }

    private List<IndexData> getFailedList(int i, SharedMemory sharedMemory, List<IndexData> list) {
        if (i == SearchResult.SUCCESS.getRetCode()) {
            return Collections.emptyList();
        }
        if (i == SearchResult.FAIL.getRetCode()) {
            return SharedMemoryHelper.readIndexDataList(sharedMemory);
        }
        return list;
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public boolean deleteById(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(str3);
        if (deleteByTerm(str, str2, "uniqueIdentifier", arrayList).size() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public int setIndexForm(String str, int i, List<IndexForm> list) {
        this.searchService = this.abilityConnectionListener.getSearchService();
        if (this.searchService == null) {
            DSLog.et("SearchServiceAbility", "Failed to setIndexForm, error: searchService is null.", new Object[0]);
            return 0;
        }
        try {
            return this.searchService.setIndexForm(str, i, list, this.mContext.getPackageName());
        } catch (RemoteException e) {
            DSLog.et("SearchServiceAbility", "Failed to setIndexForm, errMsg: %s", new Object[]{e.getMessage()});
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.huawei.searchabilitymanager.client.SearchServiceAbility] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.os.SharedMemory] */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.os.SharedMemory] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public List<IndexData> delete(String str, String str2, List<IndexData> list) throws Throwable {
        SharedMemory sharedMemory;
        SharedMemory sharedMemory2;
        SharedMemory sharedMemory3;
        SharedMemory sharedMemory4;
        List<IndexData> listDelete;
        ?? r7 = this;
        r7.searchService = r7.abilityConnectionListener.getSearchService();
        if (r7.searchService == null) {
            DSLog.et("SearchServiceAbility", "Failed to delete index, error: searchService is null", new Object[0]);
            return list;
        }
        if (list != null && !list.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedMemory sharedMemoryCreate = null;
            try {
                try {
                    ?? r8 = 10485760;
                    ?? r82 = 10485760;
                    ?? r83 = 10485760;
                    ?? r84 = 10485760;
                    SharedMemory sharedMemoryCreate2 = SharedMemory.create("SearchDataSharedMemory", 10485760);
                    try {
                        try {
                            if (SharedMemoryHelper.writeIndexDataList(list, sharedMemoryCreate2) > 153600) {
                                sharedMemoryCreate = SharedMemory.create("SearchFailedIndexSharedMemory", 10485760);
                                if (r7.searchService == null) {
                                    try {
                                        DSLog.et("SearchServiceAbility", "Failed to delete large index, error: searchService is null", new Object[0]);
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate2);
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        return list;
                                    } catch (RemoteException e) {
                                        e = e;
                                        sharedMemory3 = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        DSLog.et("SearchServiceAbility", "Failed to delete index, remote error, errMsg: %s", new Object[]{e.getMessage()});
                                        r7 = sharedMemory3;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        return list;
                                    } catch (ErrnoException e2) {
                                        e = e2;
                                        sharedMemory2 = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        DSLog.et("SearchServiceAbility", "Failed to delete index, read reply memory error, errMsg: %s", new Object[]{e.getMessage()});
                                        r7 = sharedMemory2;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        return list;
                                    } catch (BufferOverflowException e3) {
                                        e = e3;
                                        sharedMemory = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        DSLog.et("SearchServiceAbility", "Failed to delete index, the data is out of memory, errMsg: %s", new Object[]{e.getMessage()});
                                        r7 = sharedMemory;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        return list;
                                    } catch (Throwable th) {
                                        th = th;
                                        r7 = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        throw th;
                                    }
                                }
                                sharedMemory4 = sharedMemoryCreate2;
                                listDelete = r7.getFailedList(r7.searchService.deleteLarge(str, str2, sharedMemoryCreate2, sharedMemoryCreate, r7.mContext.getPackageName()), sharedMemoryCreate, list);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("large delete ");
                                sb.append(list.size());
                                sb.append(" index cost ");
                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                DSLog.it("SearchServiceAbility", StringBuilderCache.release(sb), new Object[0]);
                            } else {
                                sharedMemory4 = sharedMemoryCreate2;
                                if (r7.searchService == null) {
                                    DSLog.et("SearchServiceAbility", "Failed to delete index originally, error: searchService is null", new Object[0]);
                                    SharedMemoryHelper.releaseMemory(sharedMemoryCreate2);
                                    SharedMemoryHelper.releaseMemory((SharedMemory) null);
                                    return list;
                                }
                                listDelete = r7.searchService.delete(str, str2, list, r7.mContext.getPackageName());
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("delete ");
                                sb2.append(list.size());
                                sb2.append(" index cost ");
                                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                DSLog.it("SearchServiceAbility", StringBuilderCache.release(sb2), new Object[0]);
                            }
                            SharedMemoryHelper.releaseMemory(sharedMemory4);
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            return listDelete;
                        } catch (RemoteException e4) {
                            e = e4;
                            sharedMemory3 = sharedMemoryCreate;
                            sharedMemoryCreate = r82;
                            DSLog.et("SearchServiceAbility", "Failed to delete index, remote error, errMsg: %s", new Object[]{e.getMessage()});
                            r7 = sharedMemory3;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            return list;
                        } catch (ErrnoException e5) {
                            e = e5;
                            sharedMemory2 = sharedMemoryCreate;
                            sharedMemoryCreate = r83;
                            DSLog.et("SearchServiceAbility", "Failed to delete index, read reply memory error, errMsg: %s", new Object[]{e.getMessage()});
                            r7 = sharedMemory2;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            return list;
                        } catch (BufferOverflowException e6) {
                            e = e6;
                            sharedMemory = sharedMemoryCreate;
                            sharedMemoryCreate = r84;
                            DSLog.et("SearchServiceAbility", "Failed to delete index, the data is out of memory, errMsg: %s", new Object[]{e.getMessage()});
                            r7 = sharedMemory;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            return list;
                        } catch (Throwable th2) {
                            th = th2;
                            r7 = sharedMemoryCreate;
                            sharedMemoryCreate = r8;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            throw th;
                        }
                    } catch (RemoteException e7) {
                        e = e7;
                        r82 = sharedMemoryCreate2;
                    } catch (ErrnoException e8) {
                        e = e8;
                        r83 = sharedMemoryCreate2;
                    } catch (BufferOverflowException e9) {
                        e = e9;
                        r84 = sharedMemoryCreate2;
                    } catch (Throwable th3) {
                        th = th3;
                        r8 = sharedMemoryCreate2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (RemoteException e10) {
                e = e10;
                sharedMemory3 = null;
            } catch (ErrnoException e11) {
                e = e11;
                sharedMemory2 = null;
            } catch (BufferOverflowException e12) {
                e = e12;
                sharedMemory = null;
            } catch (Throwable th5) {
                th = th5;
                r7 = 0;
            }
        } else {
            DSLog.et("SearchServiceAbility", "Failed to delete index, error: indexDataList is null", new Object[0]);
            return list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.huawei.searchabilitymanager.client.SearchServiceAbility] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.os.SharedMemory] */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.os.SharedMemory] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public List<IndexData> insert(String str, String str2, List<IndexData> list) throws Throwable {
        SharedMemory sharedMemory;
        SharedMemory sharedMemory2;
        SharedMemory sharedMemory3;
        SharedMemory sharedMemory4;
        List<IndexData> listInsert;
        ?? r7 = this;
        r7.searchService = r7.abilityConnectionListener.getSearchService();
        if (r7.searchService == null) {
            DSLog.et("SearchServiceAbility", "Failed to insert index, error: searchService is null", new Object[0]);
            return list;
        }
        if (list != null && !list.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedMemory sharedMemoryCreate = null;
            try {
                try {
                    ?? r8 = 10485760;
                    ?? r82 = 10485760;
                    ?? r83 = 10485760;
                    ?? r84 = 10485760;
                    SharedMemory sharedMemoryCreate2 = SharedMemory.create("SearchDataSharedMemory", 10485760);
                    try {
                        try {
                            if (SharedMemoryHelper.writeIndexDataList(list, sharedMemoryCreate2) > 153600) {
                                sharedMemoryCreate = SharedMemory.create("SearchFailedIndexSharedMemory", 10485760);
                                if (r7.searchService == null) {
                                    try {
                                        DSLog.et("SearchServiceAbility", "Failed to insert large index, error: searchService is null", new Object[0]);
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate2);
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        return list;
                                    } catch (RemoteException e) {
                                        e = e;
                                        sharedMemory3 = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        DSLog.et("SearchServiceAbility", "Failed to insert index, remote error, errMsg: %s", new Object[]{e.getMessage()});
                                        r7 = sharedMemory3;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        return list;
                                    } catch (ErrnoException e2) {
                                        e = e2;
                                        sharedMemory2 = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        DSLog.et("SearchServiceAbility", "Failed to insert index, read reply memory error, errMsg: %s", new Object[]{e.getMessage()});
                                        r7 = sharedMemory2;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        return list;
                                    } catch (BufferOverflowException e3) {
                                        e = e3;
                                        sharedMemory = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        DSLog.et("SearchServiceAbility", "Failed to insert index, the data is out of memory, errMsg: %s", new Object[]{e.getMessage()});
                                        r7 = sharedMemory;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        return list;
                                    } catch (Throwable th) {
                                        th = th;
                                        r7 = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        throw th;
                                    }
                                }
                                sharedMemory4 = sharedMemoryCreate2;
                                listInsert = r7.getFailedList(r7.searchService.insertLarge(str, str2, sharedMemoryCreate2, sharedMemoryCreate, r7.mContext.getPackageName()), sharedMemoryCreate, list);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("large insert ");
                                sb.append(list.size());
                                sb.append(" index cost ");
                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                DSLog.it("SearchServiceAbility", StringBuilderCache.release(sb), new Object[0]);
                            } else {
                                sharedMemory4 = sharedMemoryCreate2;
                                if (r7.searchService == null) {
                                    DSLog.et("SearchServiceAbility", "Failed to insert index originally, error: searchService is null", new Object[0]);
                                    SharedMemoryHelper.releaseMemory(sharedMemoryCreate2);
                                    SharedMemoryHelper.releaseMemory((SharedMemory) null);
                                    return list;
                                }
                                listInsert = r7.searchService.insert(str, str2, list, r7.mContext.getPackageName());
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("insert ");
                                sb2.append(list.size());
                                sb2.append(" index cost ");
                                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                DSLog.it("SearchServiceAbility", StringBuilderCache.release(sb2), new Object[0]);
                            }
                            SharedMemoryHelper.releaseMemory(sharedMemory4);
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            return listInsert;
                        } catch (RemoteException e4) {
                            e = e4;
                            sharedMemory3 = sharedMemoryCreate;
                            sharedMemoryCreate = r82;
                            DSLog.et("SearchServiceAbility", "Failed to insert index, remote error, errMsg: %s", new Object[]{e.getMessage()});
                            r7 = sharedMemory3;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            return list;
                        } catch (ErrnoException e5) {
                            e = e5;
                            sharedMemory2 = sharedMemoryCreate;
                            sharedMemoryCreate = r83;
                            DSLog.et("SearchServiceAbility", "Failed to insert index, read reply memory error, errMsg: %s", new Object[]{e.getMessage()});
                            r7 = sharedMemory2;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            return list;
                        } catch (BufferOverflowException e6) {
                            e = e6;
                            sharedMemory = sharedMemoryCreate;
                            sharedMemoryCreate = r84;
                            DSLog.et("SearchServiceAbility", "Failed to insert index, the data is out of memory, errMsg: %s", new Object[]{e.getMessage()});
                            r7 = sharedMemory;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            return list;
                        } catch (Throwable th2) {
                            th = th2;
                            r7 = sharedMemoryCreate;
                            sharedMemoryCreate = r8;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            throw th;
                        }
                    } catch (RemoteException e7) {
                        e = e7;
                        r82 = sharedMemoryCreate2;
                    } catch (ErrnoException e8) {
                        e = e8;
                        r83 = sharedMemoryCreate2;
                    } catch (BufferOverflowException e9) {
                        e = e9;
                        r84 = sharedMemoryCreate2;
                    } catch (Throwable th3) {
                        th = th3;
                        r8 = sharedMemoryCreate2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (RemoteException e10) {
                e = e10;
                sharedMemory3 = null;
            } catch (ErrnoException e11) {
                e = e11;
                sharedMemory2 = null;
            } catch (BufferOverflowException e12) {
                e = e12;
                sharedMemory = null;
            } catch (Throwable th5) {
                th = th5;
                r7 = 0;
            }
        } else {
            DSLog.et("SearchServiceAbility", "Failed to insert index, error: indexDataList is null", new Object[0]);
            return list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.huawei.searchabilitymanager.client.SearchServiceAbility] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.os.SharedMemory] */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.os.SharedMemory] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // com.huawei.searchabilitymanager.client.ISearchClient
    public List<IndexData> update(String str, String str2, List<IndexData> list) throws Throwable {
        SharedMemory sharedMemory;
        SharedMemory sharedMemory2;
        SharedMemory sharedMemory3;
        SharedMemory sharedMemory4;
        List<IndexData> listUpdate;
        ?? r7 = this;
        r7.searchService = r7.abilityConnectionListener.getSearchService();
        if (r7.searchService == null) {
            DSLog.et("SearchServiceAbility", "Failed to update index, error: searchService is null", new Object[0]);
            return list;
        }
        if (list != null && !list.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedMemory sharedMemoryCreate = null;
            try {
                try {
                    ?? r8 = 10485760;
                    ?? r82 = 10485760;
                    ?? r83 = 10485760;
                    ?? r84 = 10485760;
                    SharedMemory sharedMemoryCreate2 = SharedMemory.create("SearchDataSharedMemory", 10485760);
                    try {
                        try {
                            if (SharedMemoryHelper.writeIndexDataList(list, sharedMemoryCreate2) > 153600) {
                                sharedMemoryCreate = SharedMemory.create("SearchFailedIndexSharedMemory", 10485760);
                                if (r7.searchService == null) {
                                    try {
                                        DSLog.et("SearchServiceAbility", "Failed to update large index, error: searchService is null", new Object[0]);
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate2);
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        return list;
                                    } catch (RemoteException e) {
                                        e = e;
                                        sharedMemory3 = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        DSLog.et("SearchServiceAbility", "Failed to update index, remote error, errMsg: %s", new Object[]{e.getMessage()});
                                        r7 = sharedMemory3;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        return list;
                                    } catch (ErrnoException e2) {
                                        e = e2;
                                        sharedMemory2 = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        DSLog.et("SearchServiceAbility", "Failed to update index, read reply memory error, errMsg: %s", new Object[]{e.getMessage()});
                                        r7 = sharedMemory2;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        return list;
                                    } catch (BufferOverflowException e3) {
                                        e = e3;
                                        sharedMemory = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        DSLog.et("SearchServiceAbility", "Failed to update index, the data is out of memory, errMsg: %s", new Object[]{e.getMessage()});
                                        r7 = sharedMemory;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        return list;
                                    } catch (Throwable th) {
                                        th = th;
                                        r7 = sharedMemoryCreate;
                                        sharedMemoryCreate = sharedMemoryCreate2;
                                        SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                                        SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                                        throw th;
                                    }
                                }
                                sharedMemory4 = sharedMemoryCreate2;
                                listUpdate = r7.getFailedList(r7.searchService.updateLarge(str, str2, sharedMemoryCreate2, sharedMemoryCreate, r7.mContext.getPackageName()), sharedMemoryCreate, list);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("large update ");
                                sb.append(list.size());
                                sb.append(" index cost ");
                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                DSLog.it("SearchServiceAbility", StringBuilderCache.release(sb), new Object[0]);
                            } else {
                                sharedMemory4 = sharedMemoryCreate2;
                                if (r7.searchService == null) {
                                    DSLog.et("SearchServiceAbility", "Failed to update index originally, error: searchService is null", new Object[0]);
                                    SharedMemoryHelper.releaseMemory(sharedMemoryCreate2);
                                    SharedMemoryHelper.releaseMemory((SharedMemory) null);
                                    return list;
                                }
                                listUpdate = r7.searchService.update(str, str2, list, r7.mContext.getPackageName());
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("update ");
                                sb2.append(list.size());
                                sb2.append(" index cost ");
                                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                DSLog.it("SearchServiceAbility", StringBuilderCache.release(sb2), new Object[0]);
                            }
                            SharedMemoryHelper.releaseMemory(sharedMemory4);
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            return listUpdate;
                        } catch (RemoteException e4) {
                            e = e4;
                            sharedMemory3 = sharedMemoryCreate;
                            sharedMemoryCreate = r82;
                            DSLog.et("SearchServiceAbility", "Failed to update index, remote error, errMsg: %s", new Object[]{e.getMessage()});
                            r7 = sharedMemory3;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            return list;
                        } catch (ErrnoException e5) {
                            e = e5;
                            sharedMemory2 = sharedMemoryCreate;
                            sharedMemoryCreate = r83;
                            DSLog.et("SearchServiceAbility", "Failed to update index, read reply memory error, errMsg: %s", new Object[]{e.getMessage()});
                            r7 = sharedMemory2;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            return list;
                        } catch (BufferOverflowException e6) {
                            e = e6;
                            sharedMemory = sharedMemoryCreate;
                            sharedMemoryCreate = r84;
                            DSLog.et("SearchServiceAbility", "Failed to update index, the data is out of memory, errMsg: %s", new Object[]{e.getMessage()});
                            r7 = sharedMemory;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            return list;
                        } catch (Throwable th2) {
                            th = th2;
                            r7 = sharedMemoryCreate;
                            sharedMemoryCreate = r8;
                            SharedMemoryHelper.releaseMemory(sharedMemoryCreate);
                            SharedMemoryHelper.releaseMemory((SharedMemory) r7);
                            throw th;
                        }
                    } catch (RemoteException e7) {
                        e = e7;
                        r82 = sharedMemoryCreate2;
                    } catch (ErrnoException e8) {
                        e = e8;
                        r83 = sharedMemoryCreate2;
                    } catch (BufferOverflowException e9) {
                        e = e9;
                        r84 = sharedMemoryCreate2;
                    } catch (Throwable th3) {
                        th = th3;
                        r8 = sharedMemoryCreate2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (RemoteException e10) {
                e = e10;
                sharedMemory3 = null;
            } catch (ErrnoException e11) {
                e = e11;
                sharedMemory2 = null;
            } catch (BufferOverflowException e12) {
                e = e12;
                sharedMemory = null;
            } catch (Throwable th5) {
                th = th5;
                r7 = 0;
            }
        } else {
            DSLog.et("SearchServiceAbility", "Failed to update index, error: indexDataList is null", new Object[0]);
            return list;
        }
    }

    private List<String> deleteByTerm(String str, String str2, String str3, List<String> list) {
        this.searchService = this.abilityConnectionListener.getSearchService();
        if (this.searchService == null) {
            DSLog.et("SearchServiceAbility", "Failed to delete index, error: searchService is null", new Object[0]);
            return list;
        }
        try {
            return this.searchService.deleteByTerm(str, str2, str3, list, this.mContext.getPackageName());
        } catch (RemoteException e) {
            DSLog.et("SearchServiceAbility", "Failed to delete index, errMsg: %s", new Object[]{e.getMessage()});
            return list;
        }
    }
}
