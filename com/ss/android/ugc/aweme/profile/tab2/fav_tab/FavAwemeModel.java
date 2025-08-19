package com.ss.android.ugc.aweme.profile.tab2.fav_tab;

import X.C1008460cEz;
import X.C1659540tB7;
import X.C1972707hK;
import X.C21629519e6;
import X.C2262431DaA;
import X.C2262451DaC;
import X.C2262461DaD;
import X.C2262601DaR;
import X.C2263821DcP;
import X.C410240Fw3;
import X.C566650M4e;
import X.InterfaceC1023640cdT;
import X.InterfaceC410620Fwf;
import Y.ACallableS400S0100000_13;
import Y.AOSubscribeS51S1200000_13;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.api.PostAwemeRepo;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes44.dex */
public final class FavAwemeModel extends AbsPostAwemeModel {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f11868m = 0;
    public final boolean d;
    public final String e;
    public final String f;
    public int i;
    public int j;
    public final CoroutineScope l;
    public final int g = 20;
    public final LinkedHashSet<String> h = new LinkedHashSet<>();
    public final String k = "FavAwemeModel";

    @Override // X.AbstractC1023460cdB
    public final boolean isNewDataEmpty() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final int LJJ() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final int LJJI() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJJIJIL() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedItemList) t2).isHasLocateItem()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJJIJL() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedItemList) t2).getHotsoonHasMore() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((FeedItemList) t2).getItems();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedItemList) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIILIIL() {
        int i;
        FeedItemList data = getData();
        if (this.d) {
            i = 1000;
        } else {
            i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        C2262431DaA.LJJJJLL(data, i);
        super.LJIILIIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final String LJJIIJ() {
        T t2 = this.mData;
        if (t2 != 0) {
            return String.valueOf(((FeedItemList) t2).getHotSoonText());
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C2262601DaR LJJJJJ() {
        long maxCursor;
        int i;
        T t2;
        if (this.mListQueryType != 1 && (t2 = this.mData) != 0) {
            maxCursor = ((FeedItemList) t2).getMaxCursor();
        } else {
            maxCursor = 0;
        }
        if (this.mListQueryType == 1) {
            i = this.g;
        } else {
            i = 12;
        }
        return new C2262601DaR(2, this.e, this.f, maxCursor, i, (FeedItemList) this.mData, "", 0);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length != 1) {
            return false;
        }
        return params[0] instanceof Integer;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        return C21629519e6.LIZIZ(getItems(), aweme, this.mNotifyListeners);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS400S0100000_13(LJJJJJ(), 20), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS400S0100000_13(LJJJJJ(), 20), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        super.setItems(list);
        T t2 = this.mData;
        if (t2 == 0) {
            ?? feedItemList = new FeedItemList();
            feedItemList.setItems(list);
            this.mData = feedItemList;
            return;
        }
        ((FeedItemList) t2).setItems(list);
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if (obj instanceof Error) {
            resetLoadingStatus(message);
            AbsPostAwemeModel.LastRequestResult lastRequestResult = AbsPostAwemeModel.LastRequestResult.FAILED;
            Intrinsics.checkNotNullParameter(lastRequestResult, "<set-?>");
            this.c = lastRequestResult;
            String str = this.k;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleMsg(), 类型不匹配，发生异常，但是API重构使用的kotlin协程，导致异常被catch住，显示网络异常页面，error: ");
            sb.append(message.obj);
            PandaLog.LIZIZ(str, StringBuilderCache.release(sb));
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                Iterator<InterfaceC410620Fwf> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onFailed(new Exception("未知异常 FavAwemeModel 请求喜欢列表"));
                }
                return;
            }
            return;
        }
        super.handleMsg(message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!checkParams(Arrays.copyOf(params, params.length))) {
            return false;
        }
        this.mIsLoading = true;
        Object obj = params[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        this.mListQueryType = ((Integer) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awememodel sendrequest queryType:");
        sb.append(this.mListQueryType);
        ALog.d("Net_Diag", StringBuilderCache.release(sb));
        int i = this.mListQueryType;
        if (i != 1) {
            if (i == 4) {
                loadMoreList(Arrays.copyOf(params, params.length));
            }
        } else {
            T t2 = this.mData;
            if (t2 != 0) {
                ((FeedItemList) t2).setInvalidItemCount(0);
            }
            System.currentTimeMillis();
            refreshList(Arrays.copyOf(params, params.length));
        }
        return true;
    }

    public final File LJJJJ(String str) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null || !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.exists()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getPath());
        sb.append(File.separator);
        sb.append("aweme_publish");
        File file = new File(StringBuilderCache.release(sb));
        try {
            if (!file.exists()) {
                if (!file.mkdirs()) {
                    return null;
                }
            }
        } catch (SecurityException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.fav.fav2", "cafioffirpagpo", "java/lang/SecurityException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(file.getPath());
        sb2.append(File.separator);
        C2263821DcP c2263821DcP = C2263821DcP.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C2262451DaC.LIZ);
        sb3.append(str);
        sb2.append(c2263821DcP.LJIIIZ(StringBuilderCache.release(sb3)));
        return new File(sb2.toString());
    }

    public final FeedItemList LJJJJIZL(String str) {
        FeedItemList feedItemList;
        FileReader fileReader;
        String strLJ;
        File fileLJJJJ = LJJJJ(str);
        if (fileLJJJJ != null && fileLJJJJ.exists()) {
            synchronized (this) {
                try {
                    strLJ = FileUtils.LJ(fileLJJJJ, "UTF-8");
                } catch (OutOfMemoryError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.fav.fav2", "cacfeitlioffirpagpo", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    try {
                        fileReader = new FileReader(fileLJJJJ);
                        feedItemList = (FeedItemList) GsonProvider.CC.get().getGson().fromJson((Reader) fileReader, FeedItemList.class);
                    } catch (Exception e2) {
                        e = e2;
                        feedItemList = null;
                    }
                    try {
                        fileReader.close();
                    } catch (Exception e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.fav.fav2", "cacfeitlioffirpagpo", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return feedItemList;
                    }
                    return feedItemList;
                }
            }
            if (!TextUtils.isEmpty(strLJ)) {
                try {
                    return (FeedItemList) GsonProvider.CC.get().getGson().fromJson(strLJ, FeedItemList.class);
                } catch (JsonIOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pr.tab2.fav.fav2", "cacfeitlioffirpagpo", "com/google/gson/JsonIOException", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e4);
                    return null;
                } catch (JsonSyntaxException e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.pr.tab2.fav.fav2", "cacfeitlioffirpagpo", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e5);
                    return null;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.pr.tab2.fav.fav2", "cacfeitlioffirpagpo", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e6);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList, java.lang.Object] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        int i;
        ?? data = (FeedItemList) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        C1972707hK.LIZ.LJII(data.getLogPb(), data.getRequestId());
        boolean zIsEmpty = CollectionUtils.isEmpty(data.getItems());
        AbsPostAwemeModel.LastRequestResult lastRequestResult = AbsPostAwemeModel.LastRequestResult.SUCCESS;
        Intrinsics.checkNotNullParameter(lastRequestResult, "<set-?>");
        this.c = lastRequestResult;
        T t2 = this.mData;
        if (t2 != 0) {
            ((FeedItemList) t2).setInvalidItemCount(data.getInvalidItemCount());
            ((FeedItemList) this.mData).setInvalidItemText(data.getInvalidItemText());
            ((FeedItemList) this.mData).setHidingInvalidItem(data.getHidingInvalidItem());
            ((FeedItemList) this.mData).setIsClearInvalidItem(data.getIsClearInvalidItem());
            ((FeedItemList) this.mData).setHotSoonText(data.getHotSoonText());
            ((FeedItemList) this.mData).setHotsoonFilteredCount(data.getHotsoonFilteredCount());
            ((FeedItemList) this.mData).setHotSearchGuideWord(data.getHotSearchGuideWord());
            ((FeedItemList) this.mData).setHotsoonHasMore(data.getHotsoonHasMore());
        }
        if (!CollectionUtils.isEmpty(data.getInvalidItemIdList())) {
            LinkedHashSet<String> linkedHashSet = this.h;
            List<String> invalidItemIdList = data.getInvalidItemIdList();
            Intrinsics.checkNotNull(invalidItemIdList);
            linkedHashSet.addAll(invalidItemIdList);
        }
        if (!zIsEmpty) {
            if (this.d) {
                i = 1000;
            } else {
                i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            int size = 0;
            C2262431DaA.LJJJJLI(data, false, 2, i);
            int i2 = this.mListQueryType;
            if (i2 != 1) {
                if (i2 == 4) {
                    data.size();
                    this.i++;
                    T t3 = this.mData;
                    if (t3 != 0) {
                        size = ((FeedItemList) t3).size();
                    }
                    this.j = size;
                    T t4 = this.mData;
                    if (t4 == 0) {
                        this.mData = data;
                    } else {
                        if (CollectionUtils.isEmpty(((FeedItemList) t4).getItems())) {
                            ((FeedItemList) this.mData).setItems(data.getItems());
                        } else {
                            List<Aweme> items = ((FeedItemList) this.mData).getItems();
                            Intrinsics.checkNotNull(items);
                            List<Aweme> items2 = data.getItems();
                            List<Aweme> items3 = ((FeedItemList) this.mData).getItems();
                            if (items2 != null && items3 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Aweme aweme : items2) {
                                    arrayList.add(aweme);
                                    Iterator<Aweme> it = items3.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (TextUtils.equals(aweme.getAid(), it.next().getAid())) {
                                                arrayList.remove(aweme);
                                                break;
                                            }
                                        }
                                    }
                                }
                                items2 = arrayList;
                            }
                            Intrinsics.checkNotNull(items2);
                            items.addAll(items2);
                        }
                        ((FeedItemList) this.mData).setMaxCursor(data.getMaxCursor());
                        ((FeedItemList) this.mData).setHasMore(data.getHasMore() & ((FeedItemList) this.mData).getHasMore());
                    }
                    if (this.d) {
                        List<Aweme> items4 = ((FeedItemList) this.mData).getItems();
                        Intrinsics.checkNotNull(items4);
                        int size2 = items4.size();
                        List<Aweme> items5 = data.getItems();
                        Intrinsics.checkNotNull(items5);
                        if (size2 - items5.size() <= 10) {
                            int hasMore = data.getHasMore();
                            long maxCursor = data.getMaxCursor();
                            long minCursor = data.getMinCursor();
                            List<Aweme> items6 = data.getItems();
                            Intrinsics.checkNotNull(items6);
                            C566650M4e.LIZLLL(2, hasMore, items6.size(), maxCursor, minCursor, true);
                        }
                    }
                }
            } else {
                this.i = 1;
                this.j = 0;
                this.mData = data;
                if (this.d) {
                    int hasMore2 = data.getHasMore();
                    long maxCursor2 = data.getMaxCursor();
                    long minCursor2 = data.getMinCursor();
                    List<Aweme> items7 = data.getItems();
                    Intrinsics.checkNotNull(items7);
                    C566650M4e.LIZLLL(2, hasMore2, items7.size(), maxCursor2, minCursor2, false);
                }
            }
        } else {
            T t5 = this.mData;
            if (t5 != 0) {
                ((FeedItemList) t5).setHasMore(data.getHasMore());
                ((FeedItemList) this.mData).setMaxCursor(data.getMaxCursor());
            } else {
                this.mData = data;
            }
        }
        C410240Fw3.LIZ(((FeedItemList) this.mData).getItems());
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIIJJI(Aweme aweme, String str) {
        Observable.create(new AOSubscribeS51S1200000_13(this, str, aweme, 0)).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIILL(Aweme aweme, String str) {
        Observable.create(new AOSubscribeS51S1200000_13(this, str, aweme, 1)).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIIZILJ(String str, Collection collection) {
        if (!((ArrayList) collection).isEmpty()) {
            Observable.create(new AOSubscribeS51S1200000_13(this, str, collection, 2)).subscribeOn(Schedulers.io()).subscribe();
        }
    }

    public final void LJJJJI(FeedItemList feedItemList, String str) {
        synchronized (this) {
            File fileLJJJJ = LJJJJ(str);
            if (fileLJJJJ == null) {
                return;
            }
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileLJJJJ));
                try {
                    outputStreamWriter.write(GsonProvider.CC.get().getGson().toJson(feedItemList));
                } catch (OutOfMemoryError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.fav.fav2", "capoli", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    FileWriter fileWriter = new FileWriter(fileLJJJJ);
                    GsonProvider.CC.get().getGson().toJson(feedItemList, fileWriter);
                    fileWriter.flush();
                    fileWriter.close();
                }
                outputStreamWriter.close();
                C2262461DaD.LJII(feedItemList);
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab2.fav.fav2", "capoli", "java/io/IOException", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJJJJL(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r11, kotlin.coroutines.Continuation<? super X.C084B> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel$removeFavoriteVideos$1
            if (r0 == 0) goto Lb7
            r6 = r12
            com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel$removeFavoriteVideos$1 r6 = (com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel$removeFavoriteVideos$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb7
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r9 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 1
            if (r0 == 0) goto L62
            if (r0 != r5) goto Lc3
            java.lang.Object r8 = r6.L$1
            java.util.Set r8 = (java.util.Set) r8
            java.lang.Object r1 = r6.L$0
            X.0G80 r1 = (X.C0G80) r1
            kotlin.ResultKt.throwOnFailure(r9)
        L2a:
            X.084B r9 = (X.C084B) r9
            int r0 = r9.LIZ()
            if (r0 != 0) goto Lc2
            T r4 = r1.mData
            com.ss.android.ugc.aweme.feed.model.FeedItemList r4 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r4
            java.util.List r0 = r4.getItems()
            if (r0 == 0) goto Lbe
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L45:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lbf
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getAid()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r8, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L45
            r3.add(r1)
            goto L45
        L62:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.List r8 = X.C414301cY.LIZ(r11)
            java.lang.String r4 = X.C414301cY.LIZIZ(r8)
            com.google.gson.JsonObject r3 = new com.google.gson.JsonObject
            r3.<init>()
            java.util.Iterator r2 = r11.iterator()
        L76:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            boolean r0 = r0.isAwemeFromXiGua()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r3.addProperty(r1, r0)
            goto L76
        L92:
            java.util.Set r8 = kotlin.collections.CollectionsKt.toSet(r8)
            java.lang.Class<com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeRepo> r0 = com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeRepo.class
            java.lang.Object r2 = X.C09H3.LIZ(r0)
            com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeRepo r2 = (com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeRepo) r2
            java.lang.String r1 = r3.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6.L$0 = r10
            r6.L$1 = r8
            r6.label = r5
            java.lang.Object r9 = r2.cancelFavorite(r4, r1, r6)
            if (r9 != r7) goto Lb4
            return r7
        Lb4:
            r1 = r10
            goto L2a
        Lb7:
            com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel$removeFavoriteVideos$1 r6 = new com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel$removeFavoriteVideos$1
            r6.<init>(r10, r12)
            goto L12
        Lbe:
            r3 = 0
        Lbf:
            r4.setItems(r3)
        Lc2:
            return r9
        Lc3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel.LJJJJJL(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public FavAwemeModel(boolean z, String str, String str2) {
        this.d = z;
        this.e = str;
        this.f = str2;
        new PostAwemeRepo();
        this.l = CoroutineScopeKt.MainScope();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJIJJ(Aweme aweme, Aweme aweme2, String str) {
        if (getItems() == null) {
            return false;
        }
        List<Aweme> items = getItems();
        Intrinsics.checkNotNull(items);
        if (items.isEmpty() || aweme == null) {
            return false;
        }
        List<Aweme> items2 = getItems();
        Intrinsics.checkNotNull(items2);
        int size = items2.size();
        for (int i = 0; i < size; i++) {
            List<Aweme> items3 = getItems();
            Intrinsics.checkNotNull(items3);
            Aweme aweme3 = items3.get(i);
            Intrinsics.checkNotNull(aweme3);
            if (TextUtils.equals(aweme3.getAid(), aweme.getAid())) {
                break;
            }
            if (TextUtils.equals(aweme3.getAid(), str) || C1659540tB7.LIZJ(aweme3, aweme)) {
                String aid = aweme3.getAid();
                List<Aweme> items4 = getItems();
                Intrinsics.checkNotNull(items4);
                int size2 = items4.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    List<Aweme> items5 = getItems();
                    Intrinsics.checkNotNull(items5);
                    Aweme aweme4 = items5.get(i2);
                    Intrinsics.checkNotNull(aweme4);
                    if (TextUtils.equals(aweme4.getAid(), aid) || C1659540tB7.LIZJ(aweme4, aweme)) {
                        if (aweme4.getStoryGroup() != null) {
                            StoryGroupStruct storyGroup = aweme4.getStoryGroup();
                            Intrinsics.checkNotNull(storyGroup);
                            if (storyGroup.getTotal() >= 2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(" wrappedAwemeId: ");
                                sb.append(aweme4.getAid());
                                sb.append(" total: ");
                                StoryGroupStruct storyGroup2 = aweme4.getStoryGroup();
                                Intrinsics.checkNotNull(storyGroup2);
                                sb.append(storyGroup2.getTotal());
                                sb.append(" deleteItem: ");
                                sb.append(aweme.getAid());
                                StringBuilderCache.release(sb);
                                C1659540tB7.LIZIZ(aweme4, aweme, aweme2);
                                for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                                    if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                                        ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemChanged(i2);
                                    }
                                }
                                return true;
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" wrappedAwemeId ");
                        sb2.append(aweme4.getAid());
                        sb2.append(" deleteItem: ");
                        sb2.append(aweme.getAid());
                        StringBuilderCache.release(sb2);
                        C21629519e6.LIZIZ(getItems(), aweme4, this.mNotifyListeners);
                        return true;
                    }
                }
                return false;
            }
        }
        return C21629519e6.LIZIZ(getItems(), aweme, this.mNotifyListeners);
    }
}
