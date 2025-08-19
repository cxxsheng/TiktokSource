package com.ss.android.ugc.aweme.im.sdk.chat.media;

import X.C1849320y7D;
import X.C1866710yZG;
import X.C364301Mw;
import X.C549830Lac;
import X.C558560Loh;
import X.InterfaceC558320LoJ;
import X.InterfaceC558490Loa;
import X.InterfaceC558570Loi;
import X.InterfaceC559030LpS;
import Y.AConsumerS100S0100000_13;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ResourceUrlValidTimeSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.net.download.ResourceUrlApi;
import com.ss.android.ugc.aweme.im.service.netapi.BatchResourceUrlResponse;
import com.ss.android.ugc.aweme.im.service.netapi.ResourceUrlResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes6.dex */
public class EncryptUrlModel extends UrlModel implements InterfaceC558570Loi {
    public static final Parcelable.Creator<EncryptUrlModel> CREATOR = new Parcelable.Creator<EncryptUrlModel>() { // from class: X.0Log
        @Override // android.os.Parcelable.Creator
        public final EncryptUrlModel[] newArray(int i) {
            return new EncryptUrlModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EncryptUrlModel createFromParcel(Parcel parcel) {
            return new EncryptUrlModel(parcel);
        }
    };

    @SerializedName("large_url_list")
    public List<String> largeUrlList;

    @SerializedName("long_url_list")
    public List<String> longUrlList;

    @SerializedName("md5")
    public String md5;

    @SerializedName("medium_url_list")
    public List<String> mediumUrlList;

    @SerializedName("oid")
    public String oid;

    @SerializedName("origin_url_list")
    public List<String> originUrlList;

    @SerializedName("skey")
    public String skey;

    @SerializedName("still_url_list")
    public List<String> stillUrlList;

    @SerializedName("thumb_url_list")
    public List<String> thumbUrlList;

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EncryptUrlModel() {
    }

    public List<String> getLargeUrlList() {
        return this.largeUrlList;
    }

    public String getMd5() {
        return this.md5;
    }

    public List<String> getMediumUrlList() {
        return this.mediumUrlList;
    }

    public String getOid() {
        return this.oid;
    }

    public List<String> getOriginUrlList() {
        return this.originUrlList;
    }

    public String getSkey() {
        return this.skey;
    }

    public List<String> getStillUrlList() {
        return this.stillUrlList;
    }

    public List<String> getThumbUrlList() {
        return this.thumbUrlList;
    }

    public boolean hasUrlList() {
        if (LIZIZ(this.thumbUrlList) && LIZIZ(this.mediumUrlList) && LIZIZ(this.largeUrlList) && LIZIZ(this.originUrlList) && LIZIZ(this.stillUrlList)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.oid, this.skey, this.md5, this.thumbUrlList, this.mediumUrlList, this.largeUrlList, this.originUrlList, this.stillUrlList);
    }

    public void setLargeUrlList(List<String> list) {
        this.largeUrlList = list;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setMediumUrlList(List<String> list) {
        this.mediumUrlList = list;
    }

    public void setOid(String str) {
        this.oid = str;
    }

    public void setOriginUrlList(List<String> list) {
        this.originUrlList = list;
    }

    public void setSkey(String str) {
        this.skey = str;
    }

    public void setStillUrlList(List<String> list) {
        this.stillUrlList = list;
    }

    public void setThumbUrlList(List<String> list) {
        this.thumbUrlList = list;
    }

    public static UrlModel convert(EncryptUrlModel encryptUrlModel) {
        return convert(encryptUrlModel, "");
    }

    public static boolean LIZIZ(List list) {
        if (list != null && !list.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        EncryptUrlModel encryptUrlModel = (EncryptUrlModel) obj;
        if (Objects.equals(this.oid, encryptUrlModel.oid) && Objects.equals(this.skey, encryptUrlModel.skey) && Objects.equals(this.md5, encryptUrlModel.md5) && Objects.equals(this.thumbUrlList, encryptUrlModel.thumbUrlList) && Objects.equals(this.mediumUrlList, encryptUrlModel.mediumUrlList) && Objects.equals(this.largeUrlList, encryptUrlModel.largeUrlList) && Objects.equals(this.originUrlList, encryptUrlModel.originUrlList) && Objects.equals(this.stillUrlList, encryptUrlModel.stillUrlList)) {
            return true;
        }
        return false;
    }

    public List<String> getUrlListForSize(String str) {
        if (str == null) {
            str = "";
        }
        switch (str.hashCode()) {
            case -1078030475:
                if (!str.equals("medium")) {
                    return null;
                }
                return this.mediumUrlList;
            case 0:
                if (!str.equals("")) {
                    return null;
                }
                return this.originUrlList;
            case 3327612:
                if (!str.equals("long")) {
                    return null;
                }
                return this.longUrlList;
            case 102742843:
                if (!str.equals("large")) {
                    return null;
                }
                return this.largeUrlList;
            case 109765032:
                if (!str.equals("still")) {
                    return null;
                }
                return this.stillUrlList;
            case 110342614:
                if (!str.equals("thumb")) {
                    return null;
                }
                return this.thumbUrlList;
            default:
                return null;
        }
    }

    public EncryptUrlModel(Parcel parcel) {
        this.uri = parcel.readString();
        setWidth(Integer.valueOf(parcel.readInt()));
        setHeight(Integer.valueOf(parcel.readInt()));
        setUrlKey(parcel.readString());
        setSize(parcel.readLong());
        setFileHash(parcel.readString());
        this.aK = parcel.readString();
        this.fileCheckSum = parcel.readString();
        this.urlList = parcel.createStringArrayList();
        this.downUrlList = parcel.createStringArrayList();
        this.bgimgUrl = parcel.readString();
        this.oid = parcel.readString();
        this.skey = parcel.readString();
        this.md5 = parcel.readString();
        this.thumbUrlList = parcel.createStringArrayList();
        this.mediumUrlList = parcel.createStringArrayList();
        this.largeUrlList = parcel.createStringArrayList();
        this.originUrlList = parcel.createStringArrayList();
        this.stillUrlList = parcel.createStringArrayList();
    }

    public static String LIZ(String str) {
        boolean zEnableBoe;
        if (str == null) {
            str = "";
        }
        zEnableBoe = PlatformAbility.LIZIZ.getLocalTest().enableBoe();
        switch (str) {
            case "medium":
                if (zEnableBoe) {
                    return "tplv-3kqv52n45a-get:medium.image";
                }
                return "tplv-x-get:medium.image";
            case "":
                if (zEnableBoe) {
                    return "tplv-3kqv52n45a-get:.image";
                }
                return "tplv-x-get:.image";
            case "long":
                if (zEnableBoe) {
                    return "tplv-3kqv52n45a-get:long.image";
                }
                return "tplv-x-get:long.image";
            case "large":
                if (zEnableBoe) {
                    return "tplv-3kqv52n45a-get:large.image";
                }
                return "tplv-x-get:large.image";
            case "still":
                if (zEnableBoe) {
                    return "tplv-3kqv52n45a-get:still.image";
                }
                return "tplv-x-get:still.image";
            case "thumb":
                if (zEnableBoe) {
                    return "tplv-3kqv52n45a-get:thumb.image";
                }
                return "tplv-x-get:thumb.image";
            default:
                if (zEnableBoe) {
                    return "tplv-3kqv52n45a-get:.image";
                }
                return "tplv-x-get:.image";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean hasUrlList(String str) {
        boolean zLIZIZ;
        str.getClass();
        switch (str.hashCode()) {
            case -1078030475:
                if (str.equals("medium")) {
                    zLIZIZ = LIZIZ(this.mediumUrlList);
                    break;
                }
                return false;
            case 0:
                if (str.equals("")) {
                    zLIZIZ = LIZIZ(this.originUrlList);
                    break;
                }
                return false;
            case 3327612:
                if (!str.equals("long") || LIZIZ(this.longUrlList) || !C558560Loh.LIZ()) {
                    return false;
                }
                return true;
            case 102742843:
                if (str.equals("large")) {
                    zLIZIZ = LIZIZ(this.largeUrlList);
                    break;
                }
                return false;
            case 109765032:
                if (str.equals("still")) {
                    zLIZIZ = LIZIZ(this.stillUrlList);
                    break;
                }
                return false;
            case 110342614:
                if (str.equals("thumb")) {
                    zLIZIZ = LIZIZ(this.thumbUrlList);
                    break;
                }
                return false;
            default:
                return false;
        }
        return !zLIZIZ;
    }

    public static UrlModel convert(UrlModel urlModel, String str) {
        List<String> urlList;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty()) {
            return null;
        }
        String str2 = urlList.get(0);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (!str2.contains("%%secretKey=")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("%%secretKey=");
            sb.append(str);
            urlList.set(0, StringBuilderCache.release(sb));
        } else if (TextUtils.isEmpty(str)) {
            urlList.set(0, "");
            return urlModel;
        }
        return urlModel;
    }

    public void batchFetchUrlList(final List<String> list, final InterfaceC558490Loa interfaceC558490Loa) {
        if (this.oid != null && list != null && !list.isEmpty()) {
            long jLIZ = ResourceUrlValidTimeSettings.LIZ();
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C549830Lac(this.oid, LIZ(it.next()), jLIZ));
            }
            ResourceUrlApi.CC.getApi().batchBuildUrlListForOid(new C364301Mw(arrayList)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new Consumer() { // from class: X.0LoZ
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    EncryptUrlModel encryptUrlModel = this.a;
                    InterfaceC558490Loa interfaceC558490Loa2 = interfaceC558490Loa;
                    List list2 = list;
                    BatchResourceUrlResponse batchResourceUrlResponse = (BatchResourceUrlResponse) obj;
                    Parcelable.Creator<EncryptUrlModel> creator = EncryptUrlModel.CREATOR;
                    encryptUrlModel.getClass();
                    if (batchResourceUrlResponse != null && batchResourceUrlResponse.LJJLIIIJLJLI() != null && batchResourceUrlResponse.LJJLIIIJLJLI().LIZ() != null) {
                        List<C408980Fu1> listLIZ = batchResourceUrlResponse.LJJLIIIJLJLI().LIZ();
                        if (list2.size() != listLIZ.size()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ResultList's size (");
                            sb.append(listLIZ.size());
                            sb.append(") does not equals sizeList's size (");
                            sb.append(list2.size());
                            sb.append(")");
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                        }
                        int iMin = Math.min(list2.size(), listLIZ.size());
                        for (int i = 0; i < iMin; i++) {
                            encryptUrlModel.setUrlListWithSize((String) list2.get(i), listLIZ.get(i).LIZIZ());
                        }
                        interfaceC558490Loa2.onSuccess(listLIZ);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("response=");
                    sb2.append(batchResourceUrlResponse);
                    interfaceC558490Loa2.onFailure(new NullPointerException(StringBuilderCache.release(sb2)));
                }
            }, new AConsumerS100S0100000_13(interfaceC558490Loa, 74));
        }
    }

    public void fetchUrlList(final String str, final InterfaceC558320LoJ interfaceC558320LoJ) {
        Observable<ResourceUrlResponse> observableBuildUrlListForOid;
        if (this.oid == null) {
            return;
        }
        final String strLIZ = LIZ(str);
        long jLIZ = ResourceUrlValidTimeSettings.LIZ();
        if (C558560Loh.LIZ() && Objects.equals(str, "long")) {
            observableBuildUrlListForOid = ResourceUrlApi.CC.getApi().buildUrlListForOid(this.oid, strLIZ, jLIZ, "%s://%v/%v~%v");
        } else {
            observableBuildUrlListForOid = ResourceUrlApi.CC.getApi().buildUrlListForOid(this.oid, strLIZ, jLIZ);
        }
        observableBuildUrlListForOid.observeOn(AndroidSchedulers.mainThread()).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new Consumer() { // from class: X.0LoG
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                EncryptUrlModel encryptUrlModel = this.a;
                InterfaceC558320LoJ interfaceC558320LoJ2 = interfaceC558320LoJ;
                String str2 = str;
                String str3 = strLIZ;
                ResourceUrlResponse resourceUrlResponse = (ResourceUrlResponse) obj;
                Parcelable.Creator<EncryptUrlModel> creator = EncryptUrlModel.CREATOR;
                encryptUrlModel.getClass();
                if (resourceUrlResponse != null && resourceUrlResponse.LJJLIIIJLJLI() != null) {
                    C408980Fu1 c408980Fu1LJJLIIIJLJLI = resourceUrlResponse.LJJLIIIJLJLI();
                    encryptUrlModel.setUrlListWithSize(str2, c408980Fu1LJJLIIIJLJLI.LIZIZ());
                    interfaceC558320LoJ2.LIZ(c408980Fu1LJJLIIIJLJLI);
                    EncryptUrlModel.LIZJ(str3, "", true);
                    return;
                }
                interfaceC558320LoJ2.onFailure(new IllegalStateException("Response body is null"));
            }
        }, new Consumer() { // from class: X.0LoH
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                EncryptUrlModel encryptUrlModel = this.a;
                InterfaceC558320LoJ interfaceC558320LoJ2 = interfaceC558320LoJ;
                String str2 = strLIZ;
                Throwable th = (Throwable) obj;
                Parcelable.Creator<EncryptUrlModel> creator = EncryptUrlModel.CREATOR;
                encryptUrlModel.getClass();
                interfaceC558320LoJ2.onFailure(th);
                EncryptUrlModel.LIZJ(str2, th.getMessage(), false);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public void setUrlListWithSize(String str, List<String> list) {
        if (str == null) {
            str = "";
        }
        switch (str.hashCode()) {
            case -1078030475:
                if (str.equals("medium")) {
                    this.mediumUrlList = list;
                    break;
                }
                break;
            case 0:
                if (str.equals("")) {
                    this.originUrlList = list;
                    break;
                }
                break;
            case 3327612:
                if (str.equals("long")) {
                    this.longUrlList = list;
                    break;
                }
                break;
            case 102742843:
                if (str.equals("large")) {
                    this.largeUrlList = list;
                    break;
                }
                break;
            case 109765032:
                if (str.equals("still")) {
                    this.stillUrlList = list;
                    break;
                }
                break;
            case 110342614:
                if (str.equals("thumb")) {
                    this.thumbUrlList = list;
                    break;
                }
                break;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uri);
        parcel.writeInt(getWidth().intValue());
        parcel.writeInt(getHeight().intValue());
        parcel.writeString(getUrlKey());
        parcel.writeLong(getSize());
        parcel.writeString(getFileHash());
        parcel.writeString(getaK());
        parcel.writeString(getFileCheckSum());
        parcel.writeStringList(this.urlList);
        parcel.writeStringList(this.downUrlList);
        parcel.writeString(this.bgimgUrl);
        parcel.writeString(this.oid);
        parcel.writeString(this.skey);
        parcel.writeString(this.md5);
        parcel.writeStringList(this.thumbUrlList);
        parcel.writeStringList(this.mediumUrlList);
        parcel.writeStringList(this.largeUrlList);
        parcel.writeStringList(this.originUrlList);
        parcel.writeStringList(this.stillUrlList);
    }

    public static UrlModel convert(EncryptUrlModel encryptUrlModel, String str) {
        ArrayList arrayList;
        if (encryptUrlModel == null) {
            return null;
        }
        List<String> urlListForSize = encryptUrlModel.getUrlListForSize(str);
        if (urlListForSize != null) {
            arrayList = new ArrayList(urlListForSize);
        } else {
            arrayList = new ArrayList();
        }
        for (int i = 0; i < arrayList.size(); i++) {
            String str2 = (String) arrayList.get(i);
            if (str2 != null) {
                if (!str2.contains("%%secretKey=")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append("%%secretKey=");
                    sb.append(encryptUrlModel.skey);
                    arrayList.set(i, StringBuilderCache.release(sb));
                } else if (TextUtils.isEmpty(encryptUrlModel.skey)) {
                    arrayList.set(i, "");
                }
            }
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(arrayList);
        urlModel.setSize(encryptUrlModel.getSize());
        return urlModel;
    }

    public static void LIZJ(String str, String str2, boolean z) {
        String str3;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z) {
            str3 = "success";
        } else {
            str3 = "failure";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("result", str3);
        c1849320y7D.LJJIFFI("format", str);
        c1849320y7D.LJJIFFI(MiPushMessage.KEY_EXTRA, str2);
        C1866710yZG.LJFF("rd_im_fetch_url_result", c1849320y7D.builder());
    }

    public static UrlModel convert(EncryptUrlModel encryptUrlModel, String str, boolean z) {
        ArrayList arrayList;
        if (encryptUrlModel == null) {
            return null;
        }
        List<String> urlListForSize = encryptUrlModel.getUrlListForSize(str);
        if ((urlListForSize == null || urlListForSize.isEmpty()) && z) {
            return convert(encryptUrlModel, "");
        }
        if (urlListForSize != null) {
            arrayList = new ArrayList(urlListForSize);
        } else {
            arrayList = new ArrayList();
        }
        for (int i = 0; i < arrayList.size(); i++) {
            String str2 = (String) arrayList.get(i);
            if (str2 != null) {
                if (!str2.contains("%%secretKey=")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append("%%secretKey=");
                    sb.append(encryptUrlModel.skey);
                    arrayList.set(i, StringBuilderCache.release(sb));
                } else if (TextUtils.isEmpty(encryptUrlModel.skey)) {
                    arrayList.set(i, "");
                }
            }
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(arrayList);
        urlModel.setSize(encryptUrlModel.getSize());
        return urlModel;
    }
}
