package com.ss.android.ugc.aweme.fund.redpacket.xbridge.idlbridges;

import X.C0KAU;
import X.C0KAV;
import X.C0KAX;
import X.C1754270vdu;
import X.C1900090zR6;
import X.C1AYN;
import X.C23435090c;
import X.C500380Jd3;
import Y.AObjectS181S0100000_44;
import android.app.Activity;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadKeys;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketUploadConfigViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.xbridge.idlbridges.XRedPacketCoverUploadMethod;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import com.ss.bduploader.BDVideoUploader;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class XRedPacketCoverUploadMethod extends C0KAV {
    public Context d;
    public CompletionBlock<C0KAX> i;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f10310m;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public BDImageXUploader f10311t;
    public BDVideoUploader u;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 361));
    public final AObjectS181S0100000_44 f = new AObjectS181S0100000_44(this, 199);
    public final AObjectS181S0100000_44 g = new AObjectS181S0100000_44(this, 198);
    public String h = "";
    public String j = "";
    public String k = "";
    public String n = "";
    public String o = "";
    public String p = "";
    public String q = "";
    public RedPacketUploadManager.UploadType r = RedPacketUploadManager.UploadType.TYPE_IMAGE;

    public final void LJI() {
        LiveData liveData;
        LiveData liveData2;
        RedPacketUploadConfigViewModel redPacketUploadConfigViewModel = (RedPacketUploadConfigViewModel) this.e.getValue();
        if (redPacketUploadConfigViewModel != null && (liveData2 = (LiveData) redPacketUploadConfigViewModel.a.getValue()) != null) {
            liveData2.removeObserver(this.f);
        }
        RedPacketUploadConfigViewModel redPacketUploadConfigViewModel2 = (RedPacketUploadConfigViewModel) this.e.getValue();
        if (redPacketUploadConfigViewModel2 != null && (liveData = (LiveData) redPacketUploadConfigViewModel2.b.getValue()) != null) {
            liveData.removeObserver(this.g);
        }
    }

    public final void LJFF() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("uploadId", this.h);
        jsonObject.addProperty("errorCode", (Number) 0);
        jsonObject.addProperty("isFinish", (Number) 0);
        jsonObject.addProperty("progress", Integer.valueOf(this.f10310m));
        jsonObject.addProperty("fileType", Integer.valueOf(this.l));
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Event event = new Event("AWEIMRedPacketCoverUploadPublish", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", string)));
        EventCenter.enqueueEvent(event);
    }

    public final void LJ(int i) {
        String str;
        if (this.r == RedPacketUploadManager.UploadType.TYPE_VIDEO) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "image";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.s;
        EventMapBuilder eventMapBuilderLIZJ = C1AYN.LIZJ("");
        eventMapBuilderLIZJ.appendParam("type", str);
        eventMapBuilderLIZJ.appendParam("cost_time", jCurrentTimeMillis);
        eventMapBuilderLIZJ.appendParam("result", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_redpacket_jsb_cost_time", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logJsbCostTime", "(Ljava/lang/String;JI)V", "0");
    }

    public final void LIZJ(String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("uploadId", this.h);
        jsonObject.addProperty("errorCode", (Number) 0);
        jsonObject.addProperty("isFinish", (Number) 1);
        jsonObject.addProperty("progress", (Number) 100);
        jsonObject.addProperty("fileType", Integer.valueOf(this.l));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("storeId", this.n);
        jsonObject.add("image", jsonObject2);
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("vid", this.o);
        jsonObject.add(UGCMonitor.TYPE_VIDEO, jsonObject3);
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Event event = new Event("AWEIMRedPacketCoverUploadPublish", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", string)));
        EventCenter.enqueueEvent(event);
        BDImageXUploader bDImageXUploader = this.f10311t;
        if (bDImageXUploader != null) {
            bDImageXUploader.cancelUpload();
        }
        BDVideoUploader bDVideoUploader = this.u;
        if (bDVideoUploader != null) {
            bDVideoUploader.cancelUpload();
        }
        LJI();
        LJ(1);
        LIZLLL(1, string, str);
    }

    public final void LIZIZ(int i, String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("uploadId", this.h);
        jsonObject.addProperty("errorCode", Integer.valueOf(i));
        jsonObject.addProperty("isFinish", (Number) 0);
        jsonObject.addProperty("progress", Integer.valueOf(this.f10310m));
        jsonObject.addProperty("fileType", Integer.valueOf(this.l));
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Event event = new Event("AWEIMRedPacketCoverUploadPublish", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", string)));
        EventCenter.enqueueEvent(event);
        BDImageXUploader bDImageXUploader = this.f10311t;
        if (bDImageXUploader != null) {
            bDImageXUploader.cancelUpload();
        }
        BDVideoUploader bDVideoUploader = this.u;
        if (bDVideoUploader != null) {
            bDVideoUploader.cancelUpload();
        }
        LJI();
        LJ(0);
        LIZLLL(0, string, str);
    }

    public final void LIZLLL(int i, String str, String str2) {
        C1AYN.LJIIIIZZ(i, this.q, str, str2, "");
    }

    public final void LIZ(int i, String str, CompletionBlock<C0KAX> completionBlock) {
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KAX.class);
        C0KAX c0kax = (C0KAX) xBaseModelCreateXModel;
        c0kax.setCode(Integer.valueOf(i));
        c0kax.setMsg(str);
        c0kax.setUploadId(this.h);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    public final BDImageXUploader LJII(String path, RedPacketCoverUploadKeys redPacketCoverUploadKeys, final boolean z) {
        String accessKey;
        String secretKey;
        String token;
        Intrinsics.checkNotNullParameter(path, "path");
        final BDImageXUploader bDImageXUploader = new BDImageXUploader();
        if (C1900090zR6.LJIILL(path)) {
            bDImageXUploader.setFilePath(1, new String[]{path});
        }
        String spaceName = null;
        if (redPacketCoverUploadKeys != null) {
            accessKey = redPacketCoverUploadKeys.getAccessKey();
        } else {
            accessKey = null;
        }
        bDImageXUploader.setTopAccessKey(accessKey);
        if (redPacketCoverUploadKeys != null) {
            secretKey = redPacketCoverUploadKeys.getSecretKey();
        } else {
            secretKey = null;
        }
        bDImageXUploader.setTopSecretKey(secretKey);
        if (redPacketCoverUploadKeys != null) {
            token = redPacketCoverUploadKeys.getToken();
        } else {
            token = null;
        }
        bDImageXUploader.setTopSessionToken(token);
        if (redPacketCoverUploadKeys != null) {
            spaceName = redPacketCoverUploadKeys.getSpaceName();
        }
        bDImageXUploader.setServiceID(spaceName);
        JSONObject jSONObjectLJLJJI = C1754270vdu.LIZIZ().LJLJJI();
        bDImageXUploader.setUploadDomain(jSONObjectLJLJJI.optString("domain"));
        bDImageXUploader.setFileRetryCount(jSONObjectLJLJJI.optInt("file_retry_count"));
        bDImageXUploader.setRWTimeout(jSONObjectLJLJJI.optInt("rw_timeout"));
        bDImageXUploader.setEnableHttps(jSONObjectLJLJJI.optInt("https_enable"));
        bDImageXUploader.setMaxFailTime(jSONObjectLJLJJI.optInt("max_fail_times"));
        bDImageXUploader.setSocketNum(jSONObjectLJLJJI.optInt("socket_num"));
        bDImageXUploader.setSDKMaxRetryTimeout(5);
        bDImageXUploader.setNetworkType(403, jSONObjectLJLJJI.optInt("main_network_type"));
        bDImageXUploader.setNetworkType(404, jSONObjectLJLJJI.optInt("backup_network_type"));
        bDImageXUploader.setServerParameter(C1754270vdu.LIZIZ().LJJ());
        bDImageXUploader.setObjectType("image");
        if (BoeUtils.inst().isEnableBoe()) {
            bDImageXUploader.setOpenBoe(true);
            bDImageXUploader.setEnableHttps(0);
            bDImageXUploader.setUploadDomain("vas-lf-x.snssdk.com.boe-gateway.byted.org");
        }
        bDImageXUploader.setListener(new BDImageXUploaderListener() { // from class: X.18og
            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final void onLog(int i, int i2, String str) {
            }

            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final int imageXUploadCheckNetState(int i, int i2) {
                return NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) ? 1 : 0;
            }

            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final void onNotify(int i, long j, BDImageXInfo bDImageXInfo) {
                String str;
                String str2;
                String str3;
                String str4 = "";
                if (z && i == 6) {
                    XRedPacketCoverUploadMethod xRedPacketCoverUploadMethod = this;
                    if (bDImageXInfo != null && (str3 = bDImageXInfo.mImageTosKey) != null) {
                        str4 = str3;
                    }
                    xRedPacketCoverUploadMethod.n = str4;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("uploadXImage, ");
                    if (bDImageXInfo != null) {
                        str2 = bDImageXInfo.mImageTosKey;
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    C0MRZ.LIZ("XRedPacketCoverUploadMethod", StringBuilderCache.release(sb));
                    return;
                }
                if (i != 1) {
                    if (i != 6) {
                        if (i != 7) {
                            return;
                        }
                        this.LIZIZ((int) j, "upload image fail");
                        return;
                    }
                    XRedPacketCoverUploadMethod xRedPacketCoverUploadMethod2 = this;
                    if (bDImageXInfo != null && (str = bDImageXInfo.mImageTosKey) != null) {
                        str4 = str;
                    }
                    xRedPacketCoverUploadMethod2.n = str4;
                    if (str4.length() > 0) {
                        this.LIZJ("upload image success");
                    } else {
                        this.LIZIZ((int) j, "imageId is empty");
                    }
                    bDImageXUploader.close();
                    return;
                }
                int i2 = (int) j;
                XRedPacketCoverUploadMethod xRedPacketCoverUploadMethod3 = this;
                if (i2 - xRedPacketCoverUploadMethod3.f10310m <= 20 || xRedPacketCoverUploadMethod3.l != 2) {
                    return;
                }
                xRedPacketCoverUploadMethod3.f10310m = i2;
                xRedPacketCoverUploadMethod3.LJFF();
            }
        });
        this.s = System.currentTimeMillis();
        bDImageXUploader.start();
        return bDImageXUploader;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        String string;
        String str;
        RedPacketUploadManager.UploadType uploadType;
        ComponentActivity componentActivity;
        LiveData liveData;
        LiveData liveData2;
        C0KAU params = (C0KAU) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        this.d = ownerActivity;
        if ((ownerActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) ownerActivity) != null) {
            RedPacketUploadConfigViewModel redPacketUploadConfigViewModel = (RedPacketUploadConfigViewModel) this.e.getValue();
            if (redPacketUploadConfigViewModel != null && (liveData2 = (LiveData) redPacketUploadConfigViewModel.a.getValue()) != null) {
                liveData2.observe(componentActivity, this.f);
            }
            RedPacketUploadConfigViewModel redPacketUploadConfigViewModel2 = (RedPacketUploadConfigViewModel) this.e.getValue();
            if (redPacketUploadConfigViewModel2 != null && (liveData = (LiveData) redPacketUploadConfigViewModel2.b.getValue()) != null) {
                liveData.observe(componentActivity, this.g);
            }
        }
        this.h = C500380Jd3.LIZ();
        this.i = callback;
        String str2 = "imagePath";
        this.j = String.valueOf(params.getConfig().get("imagePath"));
        this.k = String.valueOf(params.getConfig().get("videoPath"));
        this.l = C23435090c.LJFF(-1, String.valueOf(params.getConfig().get("fileType")));
        Map<String, Object> config = params.getConfig();
        if (config == null || (string = config.toString()) == null) {
            string = "";
        }
        this.p = string;
        if (this.l == 1) {
            str = "uploadIMRedPacketMediaFile_video";
        } else {
            str = "uploadIMRedPacketMediaFile_image";
        }
        this.q = str;
        this.f10310m = 0;
        this.n = "";
        this.o = "";
        if (!C1900090zR6.LJIILL(this.j) || (this.l == 1 && !C1900090zR6.LJIILL(this.k))) {
            LIZ(1, "不支持此文件类型", callback);
            LIZLLL(0, this.p, "不支持此文件类型");
            if (C1900090zR6.LJIILL(this.j)) {
                str2 = "videoPath";
            }
            C1AYN.LJIIJ(this.q, str2, this.p);
        } else if ((this.l == 2 && C1900090zR6.LJIILL(this.j)) || (this.l == 1 && C1900090zR6.LJIILL(this.k) && C1900090zR6.LJIILL(this.j))) {
            LIZ(0, "开始上传", callback);
            if (this.l == 2 && C1900090zR6.LJIILL(this.j)) {
                uploadType = RedPacketUploadManager.UploadType.TYPE_IMAGE;
            } else {
                uploadType = RedPacketUploadManager.UploadType.TYPE_VIDEO;
            }
            this.r = uploadType;
            RedPacketUploadConfigViewModel redPacketUploadConfigViewModel3 = (RedPacketUploadConfigViewModel) this.e.getValue();
            if (redPacketUploadConfigViewModel3 != null) {
                redPacketUploadConfigViewModel3.Yk1(this.r);
            }
        } else {
            LIZ(2, "未知错误", callback);
            LIZLLL(0, this.p, "未知错误");
            C1AYN.LJIIJ(this.q, "", this.p);
        }
        C1AYN.LJIIIZ(this.q, params.getConfig().toString(), "");
    }
}
