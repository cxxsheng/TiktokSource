package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1208;
import X.AnonymousClass1246;
import X.AnonymousClass1248;
import X.AnonymousClass1249;
import X.AnonymousClass1258;
import X.C0CVA;
import X.C124B;
import X.C124W;
import X.C1478570oTE;
import X.C1904840zYl;
import X.C197316121v;
import X.C197347123a;
import X.C197349123c;
import X.C19776212Iz;
import X.C412501cG;
import X.C779680UbT;
import X.InterfaceC197421125w;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.cloudgame.VideoRecord;
import com.bytedance.android.gamecp.host_api.cloudgame.VideoRecordListener;
import com.bytedance.android.gamecp.host_api.cloudgame.VideoRecordRequest;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.view.DownloadProgressDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CustomGameMessageHelper extends AbstractC197420125v {
    public static final /* synthetic */ int g = 0;
    public final /* synthetic */ C1904840zYl c;
    public AnonymousClass1246 d;
    public FragmentManager e;
    public final Lazy f;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        CGMapJumpEditorTool cGMapJumpEditorTool;
        if (Intrinsics.areEqual(this.f.getValue(), "same_style") && (cGMapJumpEditorTool = this.a.LJIILLIIL) != null) {
            cGMapJumpEditorTool.LJJIII();
        }
        this.c.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomGameMessageHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new C1904840zYl();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(middleWire, 244));
        new ALambdaS870S0100000_39(middleWire, ReportExperiment.MASK_REPORT);
    }

    public final void LJIIJ(FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            C197347123a.LIZJ("CustomGameMessageHelper supportFragmentManager is null");
        }
        this.e = fragmentManager;
        Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C0CVA.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 406), 108), new AConsumerS126S0100000_39((Function1) AFLambdaS383S0000000_25.get$arr$(203), 108));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.c.LIZ(disposableSubscribe);
        Observable observableLIZJ = C1478570oTE.LIZ().LIZJ(C779680UbT.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZJ, "register(...)");
        Disposable disposableSubscribe2 = AnonymousClass1208.LIZIZ(observableLIZJ).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 407), 108), new AConsumerS126S0100000_39((Function1) AFLambdaS383S0000000_25.get$arr$(204), 108));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.c.LIZ(disposableSubscribe2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJIIL(String message) {
        Object objCreateFailure;
        String strLIZIZ;
        Object objCreateFailure2;
        CloudGameInternalDataProvider cloudGameInternalDataProvider;
        CloudGameInternalDataProvider cloudGameInternalDataProvider2;
        C124W c124wLIZJ;
        C124W c124wLIZJ2;
        final CGMapJumpEditorTool cGMapJumpEditorTool;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        C124W c124wLIZJ3;
        Object objCreateFailure3;
        String str;
        Object obj;
        Object objCreateFailure4;
        Boolean bool;
        Integer num;
        C124W c124wLIZJ4;
        Object objCreateFailure5;
        Boolean bool2;
        Integer num2;
        C124W c124wLIZJ5;
        CloudGameInternalDataProvider cloudGameInternalDataProvider3;
        CloudGameInternalDataProvider cloudGameInternalDataProvider4;
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            objCreateFailure = (C124B) C19776212Iz.LIZJ.fromJson(message, C124B.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.cus8", "rec1game", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj2 = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C124B c124b = (C124B) objCreateFailure;
        if (c124b == null || (strLIZIZ = c124b.LIZIZ()) == null) {
            return;
        }
        switch (strLIZIZ.hashCode()) {
            case -964703251:
                if (strLIZIZ.equals("internal_sdk_params")) {
                    try {
                        objCreateFailure2 = new JSONObject(c124b.LIZ()).optString("sdk_open_id");
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.g.cl.h.cus8", "rec1game", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                        obj2 = objCreateFailure2;
                    }
                    String str2 = (String) obj2;
                    InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
                    if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
                        c124wLIZJ.LJJL(0L, str2);
                    }
                    InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
                    if (interfaceC197421125w2 != null && (cloudGameInternalDataProvider2 = (CloudGameInternalDataProvider) interfaceC197421125w2.LJIJ(CloudGameInternalDataProvider.class)) != null) {
                        cloudGameInternalDataProvider2.C.LIZ(cloudGameInternalDataProvider2, CloudGameInternalDataProvider.V[27], str2);
                    }
                    InterfaceC197421125w interfaceC197421125w3 = this.a.LIZ;
                    if (interfaceC197421125w3 != null && (cloudGameInternalDataProvider = (CloudGameInternalDataProvider) interfaceC197421125w3.LJIJ(CloudGameInternalDataProvider.class)) != null) {
                        cloudGameInternalDataProvider.D.LIZ(cloudGameInternalDataProvider, CloudGameInternalDataProvider.V[28], 0L);
                        break;
                    }
                }
                break;
            case 100571:
                if (strLIZIZ.equals("end")) {
                    InterfaceC197421125w interfaceC197421125w4 = this.a.LIZ;
                    if (interfaceC197421125w4 != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w4)) != null) {
                        c124wLIZJ2.j.LIZ.LJL("dygame_tech_cg_end_map_play", MapsKt__MapsKt.emptyMap());
                        C197347123a.LIZJ("end map play");
                    }
                    if (Intrinsics.areEqual(this.f.getValue(), "same_style")) {
                        CGMapJumpEditorTool cGMapJumpEditorTool2 = this.a.LJIILLIIL;
                        if (cGMapJumpEditorTool2 != null) {
                            cGMapJumpEditorTool2.LJJIII();
                        }
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(this, 242));
                        break;
                    }
                }
                break;
            case 109757538:
                if (strLIZIZ.equals("start")) {
                    UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(this, 241));
                    InterfaceC197421125w interfaceC197421125w5 = this.a.LIZ;
                    if (interfaceC197421125w5 != null && (c124wLIZJ3 = C197349123c.LIZJ(interfaceC197421125w5)) != null) {
                        c124wLIZJ3.j.LIZ.LJL("dygame_tech_cg_start_map_play", MapsKt__MapsKt.emptyMap());
                        C197347123a.LIZJ("start map play");
                    }
                    if (Intrinsics.areEqual(this.f.getValue(), "same_style") && (cGMapJumpEditorTool = this.a.LJIILLIIL) != null && System.currentTimeMillis() - cGMapJumpEditorTool.l >= cGMapJumpEditorTool.f7532m) {
                        cGMapJumpEditorTool.l = System.currentTimeMillis();
                        C197347123a.LIZLLL(cGMapJumpEditorTool.c, "start recording");
                        cGMapJumpEditorTool.o = true;
                        Integer value = new SettingKey<Integer>() { // from class: X.0Fq5
                        }.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        VideoRecordRequest videoRecordRequest = new VideoRecordRequest(value.intValue(), new VideoRecordListener() { // from class: X.127I
                            @Override // com.bytedance.android.gamecp.host_api.cloudgame.VideoRecordListener
                            public final void onReachMaxRecordTime(VideoRecord videoRecord) {
                                C197407125i c197407125iLIZ;
                                String tos;
                                C124W c124wLIZJ6;
                                String tos2;
                                C197347123a.LIZLLL(cGMapJumpEditorTool.c, "onReachMaxRecordTime");
                                InterfaceC197421125w interfaceC197421125w6 = cGMapJumpEditorTool.a.LIZ;
                                if (interfaceC197421125w6 != null && (c124wLIZJ6 = C197349123c.LIZJ(interfaceC197421125w6)) != null) {
                                    if (videoRecord != null) {
                                        tos2 = videoRecord.getTos();
                                    } else {
                                        tos2 = null;
                                    }
                                    c124wLIZJ6.LJJLIIIJJI(tos2, false, -1L, -1L, 99, "");
                                }
                                InterfaceC197421125w interfaceC197421125w7 = cGMapJumpEditorTool.a.LIZ;
                                if (interfaceC197421125w7 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w7)) != null) {
                                    if (videoRecord != null) {
                                        tos = videoRecord.getTos();
                                    } else {
                                        tos = null;
                                    }
                                    c197407125iLIZ.LJJLIIIJILLIZJL(tos, false, -1L, -1L, 99, null);
                                }
                            }

                            @Override // com.bytedance.android.gamecp.host_api.cloudgame.VideoRecordListener
                            public final void onComplete(int i, String str3, VideoRecord videoRecord) {
                                String recordId;
                                String tos;
                                long jCurrentTimeMillis;
                                boolean z;
                                Context context;
                                String tos2;
                                C197407125i c197407125iLIZ;
                                String tos3;
                                boolean z2;
                                long size;
                                C124W c124wLIZJ6;
                                String tos4;
                                boolean z3;
                                long size2;
                                String str4 = cGMapJumpEditorTool.c;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onComplete code: ");
                                sb.append(i);
                                sb.append(", message: ");
                                sb.append(str3);
                                sb.append(", recordId: ");
                                if (videoRecord != null) {
                                    recordId = videoRecord.getRecordId();
                                } else {
                                    recordId = null;
                                }
                                sb.append(recordId);
                                sb.append(", url: ");
                                if (videoRecord != null) {
                                    tos = videoRecord.getTos();
                                } else {
                                    tos = null;
                                }
                                sb.append(tos);
                                C197347123a.LIZLLL(str4, StringBuilderCache.release(sb));
                                if (videoRecord != null && Long.valueOf(videoRecord.getStartRecordTime()) != null) {
                                    jCurrentTimeMillis = System.currentTimeMillis() - videoRecord.getStartRecordTime();
                                } else {
                                    jCurrentTimeMillis = -1;
                                }
                                InterfaceC197421125w interfaceC197421125w6 = cGMapJumpEditorTool.a.LIZ;
                                if (interfaceC197421125w6 != null && (c124wLIZJ6 = C197349123c.LIZJ(interfaceC197421125w6)) != null) {
                                    if (videoRecord != null) {
                                        tos4 = videoRecord.getTos();
                                    } else {
                                        tos4 = null;
                                    }
                                    if (i == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (videoRecord != null) {
                                        size2 = videoRecord.getSize();
                                    } else {
                                        size2 = -1;
                                    }
                                    z = true;
                                    c124wLIZJ6.LJJLIIIJJI(tos4, z3, jCurrentTimeMillis, size2, Integer.valueOf(i), str3);
                                } else {
                                    z = true;
                                }
                                InterfaceC197421125w interfaceC197421125w7 = cGMapJumpEditorTool.a.LIZ;
                                if (interfaceC197421125w7 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w7)) != null) {
                                    if (videoRecord != null) {
                                        tos3 = videoRecord.getTos();
                                    } else {
                                        tos3 = null;
                                    }
                                    if (i == 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (videoRecord != null) {
                                        size = videoRecord.getSize();
                                    } else {
                                        size = -1;
                                    }
                                    c197407125iLIZ.LJJLIIIJILLIZJL(tos3, z2, jCurrentTimeMillis, size, Integer.valueOf(i), str3);
                                }
                                if (i != 0) {
                                    if (i != z && i != 2 && i != 3) {
                                        return;
                                    }
                                    cGMapJumpEditorTool.LJJ();
                                    return;
                                }
                                CGMapJumpEditorTool cGMapJumpEditorTool3 = cGMapJumpEditorTool;
                                cGMapJumpEditorTool3.g = videoRecord;
                                cGMapJumpEditorTool3.n = z;
                                DownloadProgressDialog downloadProgressDialog = cGMapJumpEditorTool3.j;
                                if (downloadProgressDialog == null || downloadProgressDialog.isShowing() != z) {
                                    return;
                                }
                                CGMapJumpEditorTool cGMapJumpEditorTool4 = cGMapJumpEditorTool;
                                InterfaceC197421125w interfaceC197421125w8 = cGMapJumpEditorTool4.a.LIZ;
                                if (interfaceC197421125w8 != null) {
                                    context = interfaceC197421125w8.context();
                                } else {
                                    context = null;
                                }
                                VideoRecord videoRecord2 = cGMapJumpEditorTool.g;
                                if (videoRecord2 != null) {
                                    tos2 = videoRecord2.getTos();
                                } else {
                                    tos2 = null;
                                }
                                cGMapJumpEditorTool4.LJIIJ(context, tos2, null);
                            }

                            @Override // com.bytedance.android.gamecp.host_api.cloudgame.VideoRecordListener
                            public final void onStart(int i, String str3, VideoRecord videoRecord) {
                                String recordId;
                                C197407125i c197407125iLIZ;
                                C124W c124wLIZJ6;
                                String recordId2;
                                String str4 = cGMapJumpEditorTool.c;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onStart code: ");
                                sb.append(i);
                                sb.append(", message: ");
                                sb.append(str3);
                                sb.append(", recordId: ");
                                String recordId3 = null;
                                if (videoRecord != null) {
                                    recordId = videoRecord.getRecordId();
                                } else {
                                    recordId = null;
                                }
                                sb.append(recordId);
                                C197347123a.LIZLLL(str4, StringBuilderCache.release(sb));
                                InterfaceC197421125w interfaceC197421125w6 = cGMapJumpEditorTool.a.LIZ;
                                if (interfaceC197421125w6 != null && (c124wLIZJ6 = C197349123c.LIZJ(interfaceC197421125w6)) != null) {
                                    if (videoRecord != null) {
                                        recordId2 = videoRecord.getRecordId();
                                    } else {
                                        recordId2 = null;
                                    }
                                    C124W c124w = c124wLIZJ6.j.LIZ;
                                    Pair[] pairArr = new Pair[2];
                                    pairArr[0] = TuplesKt.to("state", String.valueOf(i));
                                    if (recordId2 == null) {
                                        recordId2 = "";
                                    }
                                    pairArr[1] = TuplesKt.to("record_id", recordId2);
                                    c124w.LJL("dygame_tech_cg_start_record", MapsKt__MapsKt.mapOf(pairArr));
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("start record, state: ");
                                    sb2.append(i);
                                    C197347123a.LIZJ(StringBuilderCache.release(sb2));
                                }
                                InterfaceC197421125w interfaceC197421125w7 = cGMapJumpEditorTool.a.LIZ;
                                if (interfaceC197421125w7 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w7)) != null) {
                                    if (videoRecord != null) {
                                        recordId3 = videoRecord.getRecordId();
                                    }
                                    C197407125i c197407125i = c197407125iLIZ.i.a;
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("state", i);
                                        Result.m1866constructorimpl(jSONObject.put("recordId", recordId3));
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.b.g.cl.pro6.mon.cgm", "moclo2gastrec", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                                    }
                                    c197407125i.LJIILIIL("share", "start_record", null, null, null, jSONObject);
                                }
                                if (i != 0) {
                                    if (i != 1 && i != 2 && i != 3) {
                                        return;
                                    }
                                    cGMapJumpEditorTool.LJJ();
                                    return;
                                }
                                CGMapJumpEditorTool cGMapJumpEditorTool3 = cGMapJumpEditorTool;
                                cGMapJumpEditorTool3.g = videoRecord;
                                cGMapJumpEditorTool3.n = true;
                            }

                            @Override // com.bytedance.android.gamecp.host_api.cloudgame.VideoRecordListener
                            public final void onStop(int i, String str3, VideoRecord videoRecord) {
                                C197407125i c197407125iLIZ;
                                C124W c124wLIZJ6;
                                String str4 = cGMapJumpEditorTool.c;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onStop code: ");
                                sb.append(i);
                                sb.append(", message: ");
                                sb.append(str3);
                                C197347123a.LIZLLL(str4, StringBuilderCache.release(sb));
                                InterfaceC197421125w interfaceC197421125w6 = cGMapJumpEditorTool.a.LIZ;
                                if (interfaceC197421125w6 != null && (c124wLIZJ6 = C197349123c.LIZJ(interfaceC197421125w6)) != null) {
                                    c124wLIZJ6.j.LIZ.LJL("dygame_tech_cg_end_record", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", String.valueOf(i))));
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("start record, state: ");
                                    sb2.append(i);
                                    C197347123a.LIZJ(StringBuilderCache.release(sb2));
                                }
                                InterfaceC197421125w interfaceC197421125w7 = cGMapJumpEditorTool.a.LIZ;
                                if (interfaceC197421125w7 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w7)) != null) {
                                    C197407125i c197407125i = c197407125iLIZ.i.a;
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        Result.m1866constructorimpl(jSONObject.put("state", i));
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.b.g.cl.pro6.mon.cgm", "moclo2gastorec", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                                    }
                                    c197407125i.LJIILIIL("share", "end_record", null, null, null, jSONObject);
                                }
                                if (i != 0) {
                                    if (i != 1 && i != 2 && i != 3) {
                                        return;
                                    }
                                    cGMapJumpEditorTool.LJJ();
                                    return;
                                }
                                CGMapJumpEditorTool cGMapJumpEditorTool3 = cGMapJumpEditorTool;
                                cGMapJumpEditorTool3.g = videoRecord;
                                cGMapJumpEditorTool3.n = true;
                            }
                        });
                        InterfaceC197421125w interfaceC197421125w6 = cGMapJumpEditorTool.a.LIZ;
                        if (interfaceC197421125w6 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w6.LJFF()) != null) {
                            iXPlayApiForLiveLJFF.startVideoRecord(videoRecordRequest);
                            break;
                        }
                    }
                }
                break;
            case 1483355987:
                if (strLIZIZ.equals("internal_sdk_event")) {
                    try {
                        objCreateFailure3 = (C412501cG) GsonHelper.get().fromJson(c124b.LIZ(), C412501cG.class);
                        Result.m1866constructorimpl(objCreateFailure3);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.g.cl.h.cus8", "rec1game", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure3 = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure3);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure3)) {
                        objCreateFailure3 = null;
                    }
                    C412501cG c412501cG = (C412501cG) objCreateFailure3;
                    StringBuilder sb = new StringBuilder("receive osdk event: ");
                    if (c412501cG != null) {
                        str = c412501cG.LIZ;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sb.append(", params: ");
                    if (c412501cG != null) {
                        obj = c412501cG.LIZIZ;
                    } else {
                        obj = null;
                    }
                    sb.append(obj);
                    C197347123a.LIZJ(sb.toString());
                    if (c412501cG != null) {
                        Gson gson = GsonHelper.get();
                        String str3 = c412501cG.LIZ;
                        int iIntValue = 0;
                        if (Intrinsics.areEqual(str3, "cg_gp_login_result")) {
                            try {
                                objCreateFailure4 = (AnonymousClass1248) gson.fromJson(gson.toJsonTree(c412501cG.LIZIZ), AnonymousClass1248.class);
                                Result.m1866constructorimpl(objCreateFailure4);
                            } catch (Throwable th4) {
                                CatcherTrace.reportThrowable(th4, "c.b.g.cl.h.cus8", "rec1game", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure4 = ResultKt.createFailure(th4);
                                Result.m1866constructorimpl(objCreateFailure4);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure4)) {
                                objCreateFailure4 = null;
                            }
                            AnonymousClass1248 anonymousClass1248 = (AnonymousClass1248) objCreateFailure4;
                            StringBuilder sb2 = new StringBuilder("gp login event, isAuto: ");
                            if (anonymousClass1248 != null) {
                                bool = anonymousClass1248.LIZ;
                            } else {
                                bool = null;
                            }
                            sb2.append(bool);
                            sb2.append(", isFirst: ");
                            if (anonymousClass1248 != null) {
                                obj2 = anonymousClass1248.LIZIZ;
                            }
                            sb2.append(obj2);
                            C197347123a.LIZJ(sb2.toString());
                            if (anonymousClass1248 == null || !Intrinsics.areEqual(anonymousClass1248.LIZJ, Boolean.TRUE)) {
                                CloudGameFeedbackHelper cloudGameFeedbackHelper = this.a.LJIJI;
                                if (anonymousClass1248 != null && (num = anonymousClass1248.LIZLLL) != null) {
                                    iIntValue = num.intValue();
                                }
                                cloudGameFeedbackHelper.q = true;
                                cloudGameFeedbackHelper.r = iIntValue;
                            }
                            InterfaceC197421125w interfaceC197421125w7 = this.a.LIZ;
                            if (interfaceC197421125w7 != null && (c124wLIZJ4 = C197349123c.LIZJ(interfaceC197421125w7)) != null) {
                                c124wLIZJ4.LJJJLIIL(anonymousClass1248);
                                break;
                            }
                        } else if (Intrinsics.areEqual(str3, "cg_osdk_login_result")) {
                            try {
                                objCreateFailure5 = (AnonymousClass1249) gson.fromJson(gson.toJsonTree(c412501cG.LIZIZ), AnonymousClass1249.class);
                                Result.m1866constructorimpl(objCreateFailure5);
                            } catch (Throwable th5) {
                                CatcherTrace.reportThrowable(th5, "c.b.g.cl.h.cus8", "rec1game", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure5 = ResultKt.createFailure(th5);
                                Result.m1866constructorimpl(objCreateFailure5);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure5)) {
                                objCreateFailure5 = null;
                            }
                            AnonymousClass1249 anonymousClass1249 = (AnonymousClass1249) objCreateFailure5;
                            StringBuilder sb3 = new StringBuilder("osdk login event, isAuto: ");
                            if (anonymousClass1249 != null) {
                                bool2 = anonymousClass1249.LIZ;
                            } else {
                                bool2 = null;
                            }
                            sb3.append(bool2);
                            sb3.append(", isFirst: ");
                            if (anonymousClass1249 != null) {
                                obj2 = anonymousClass1249.LIZIZ;
                            }
                            sb3.append(obj2);
                            C197347123a.LIZJ(sb3.toString());
                            if (anonymousClass1249 != null && Intrinsics.areEqual(anonymousClass1249.LIZJ, Boolean.TRUE)) {
                                InterfaceC197421125w interfaceC197421125w8 = this.a.LIZ;
                                if (interfaceC197421125w8 != null && (cloudGameInternalDataProvider4 = (CloudGameInternalDataProvider) interfaceC197421125w8.LJIJ(CloudGameInternalDataProvider.class)) != null) {
                                    cloudGameInternalDataProvider4.C.LIZ(cloudGameInternalDataProvider4, CloudGameInternalDataProvider.V[27], anonymousClass1249.LJII);
                                }
                                InterfaceC197421125w interfaceC197421125w9 = this.a.LIZ;
                                if (interfaceC197421125w9 != null && (cloudGameInternalDataProvider3 = (CloudGameInternalDataProvider) interfaceC197421125w9.LJIJ(CloudGameInternalDataProvider.class)) != null) {
                                    cloudGameInternalDataProvider3.D.LIZ(cloudGameInternalDataProvider3, CloudGameInternalDataProvider.V[28], anonymousClass1249.LJI);
                                }
                            } else {
                                CloudGameFeedbackHelper cloudGameFeedbackHelper2 = this.a.LJIJI;
                                if (anonymousClass1249 != null && (num2 = anonymousClass1249.LIZLLL) != null) {
                                    iIntValue = num2.intValue();
                                }
                                cloudGameFeedbackHelper2.q = true;
                                cloudGameFeedbackHelper2.r = iIntValue;
                            }
                            InterfaceC197421125w interfaceC197421125w10 = this.a.LIZ;
                            if (interfaceC197421125w10 != null && (c124wLIZJ5 = C197349123c.LIZJ(interfaceC197421125w10)) != null) {
                                c124wLIZJ5.LJJJLL(anonymousClass1249);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    public final void LJIILIIL(String message, Function1<? super Boolean, Unit> function1) {
        Object objCreateFailure;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", "gamecp_custom");
            objCreateFailure = jSONObject.put("body", message);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.cus8", "senmetga", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
        if (jSONObject2 != null) {
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
                iXPlayApiForLiveLJFF.sendCustomMessage(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), new ALambdaS940S0100000_3(function1, (Function1<? super Boolean, Unit>) 24));
            }
            UtilityKotlinExtentionsKt.LJI(100L, false, false, new ALambdaS870S0100000_39(this, 243));
        }
    }

    public final void LJIIJJI(Boolean bool, String str) {
        CloudGameInternalDataProvider cloudGameInternalDataProvider;
        int type;
        Map<String, String> mapLJJJJZI;
        String strLJIIIZ;
        Object objLIZ;
        boolean z;
        String strLJIJJ;
        String string;
        String strLJFF;
        String strLJIILL;
        String strLJ;
        String strLJIIIIZZ;
        String strLJIIIZ2;
        String strLJII;
        String strLJJ;
        String strLIZJ;
        String string2;
        String string3;
        String string4;
        String string5;
        FragmentTransaction fragmentTransactionBeginTransaction;
        String str2;
        Integer num;
        Integer numLJIIJJI;
        Integer numLJIIL;
        Integer numLJIJ;
        Integer numLIZLLL;
        Integer numLJIL;
        C124W c124wLIZJ;
        MutableLiveData<C197316121v> mutableLiveData;
        C197316121v value;
        Integer num2;
        if (this.d == null) {
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            String strLJIILIIL = null;
            if (interfaceC197421125w != null) {
                cloudGameInternalDataProvider = (CloudGameInternalDataProvider) interfaceC197421125w.LJIJ(CloudGameInternalDataProvider.class);
            } else {
                cloudGameInternalDataProvider = null;
            }
            DownloadProvider downloadProviderLIZ = this.a.LIZ();
            if (downloadProviderLIZ != null && (mutableLiveData = downloadProviderLIZ.n.LIZJ) != null && (value = mutableLiveData.getValue()) != null && (num2 = value.LJII) != null) {
                type = num2.intValue();
            } else {
                type = GameStageType.NONE.getType();
            }
            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
            if (interfaceC197421125w2 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
                mapLJJJJZI = c124wLIZJ.LJJJJZI();
            } else {
                mapLJJJJZI = null;
            }
            Bundle bundle = new Bundle();
            bundle.putString("cloudGameId", this.a.LJJII);
            bundle.putString("gameName", this.a.LJJIIJ);
            if (cloudGameInternalDataProvider != null) {
                strLJIIIZ = cloudGameInternalDataProvider.LJIIIZ();
            } else {
                strLJIIIZ = null;
            }
            bundle.putString("enterFrom", strLJIIIZ);
            if (cloudGameInternalDataProvider != null) {
                objLIZ = cloudGameInternalDataProvider.v.LIZ(cloudGameInternalDataProvider, CloudGameInternalDataProvider.V[20]);
            } else {
                objLIZ = null;
            }
            int iIntValue = 1;
            if (objLIZ != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putString("isAnchor", String.valueOf(z));
            bundle.putString(Scene.SCENE_SERVICE, String.valueOf(this.a.LJJIJ));
            if (cloudGameInternalDataProvider != null) {
                strLJIJJ = cloudGameInternalDataProvider.LJIJJ();
            } else {
                strLJIJJ = null;
            }
            bundle.putString("videoId", strLJIJJ);
            if (cloudGameInternalDataProvider != null && (numLJIL = cloudGameInternalDataProvider.LJIL()) != null) {
                string = numLJIL.toString();
            } else {
                string = null;
            }
            bundle.putString("isAds", string);
            bundle.putString("bizMode", String.valueOf(this.a.LJJIJIIJI));
            if (cloudGameInternalDataProvider != null) {
                strLJFF = cloudGameInternalDataProvider.LJFF();
            } else {
                strLJFF = null;
            }
            bundle.putString("clickId", strLJFF);
            if (cloudGameInternalDataProvider != null) {
                strLJIILL = cloudGameInternalDataProvider.LJIILL();
            } else {
                strLJIILL = null;
            }
            bundle.putString("requestId", strLJIILL);
            if (cloudGameInternalDataProvider != null) {
                strLJ = cloudGameInternalDataProvider.LJ();
            } else {
                strLJ = null;
            }
            bundle.putString("adExtra", strLJ);
            if (cloudGameInternalDataProvider != null) {
                strLJIIIIZZ = cloudGameInternalDataProvider.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            bundle.putString("authorId", strLJIIIIZZ);
            bundle.putBoolean("hasChallengeAgain", this.a.LJJIJL);
            bundle.putString("enterMethod", this.a.LJJJ);
            bundle.putInt("gameStageType", type);
            String str3 = this.a.LJJJI;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            bundle.putString("contentId", str3);
            String str5 = this.a.LJJJIL;
            if (str5 == null) {
                str5 = "";
            }
            bundle.putString("promoterId", str5);
            if (cloudGameInternalDataProvider != null) {
                strLJIIIZ2 = cloudGameInternalDataProvider.LJIIIZ();
            } else {
                strLJIIIZ2 = null;
            }
            bundle.putString("trafficSource", strLJIIIZ2);
            if (cloudGameInternalDataProvider == null || (strLJII = cloudGameInternalDataProvider.LJII()) == null) {
                strLJII = "";
            }
            bundle.putString("creativeId", strLJII);
            if (cloudGameInternalDataProvider != null) {
                strLJJ = cloudGameInternalDataProvider.LJJ();
            } else {
                strLJJ = null;
            }
            bundle.putString("isOtherChannel", strLJJ);
            String json = GsonProtectorUtils.toJson(new Gson(), mapLJJJJZI);
            json.toString();
            bundle.putString("commonParams", json);
            if (cloudGameInternalDataProvider != null) {
                strLIZJ = cloudGameInternalDataProvider.LIZJ();
            } else {
                strLIZJ = null;
            }
            bundle.putString("adLogExtra", strLIZJ);
            if (cloudGameInternalDataProvider != null && (numLIZLLL = cloudGameInternalDataProvider.LIZLLL()) != null) {
                string2 = numLIZLLL.toString();
            } else {
                string2 = null;
            }
            bundle.putString("adSourceType", string2);
            if (cloudGameInternalDataProvider != null && (numLJIJ = cloudGameInternalDataProvider.LJIJ()) != null) {
                string3 = numLJIJ.toString();
            } else {
                string3 = null;
            }
            bundle.putString("stockType", string3);
            if (cloudGameInternalDataProvider != null && (numLJIIL = cloudGameInternalDataProvider.LJIIL()) != null) {
                string4 = numLJIIL.toString();
            } else {
                string4 = null;
            }
            bundle.putString("originalSystemOrigin", string4);
            if (cloudGameInternalDataProvider != null && (numLJIIJJI = cloudGameInternalDataProvider.LJIIJJI()) != null) {
                string5 = numLJIIJJI.toString();
            } else {
                string5 = null;
            }
            bundle.putString("ifDou", string5);
            if (cloudGameInternalDataProvider != null) {
                strLJIILIIL = cloudGameInternalDataProvider.LJIILIIL();
            }
            bundle.putString("promoteInstanceId", strLJIILIIL);
            CloudGameStartParam cloudGameStartParam = this.a.LJJJJ;
            if (cloudGameStartParam != null && (num = cloudGameStartParam.LJJIJLIJ) != null) {
                iIntValue = num.intValue();
            }
            bundle.putInt("ugcCanMount", iIntValue);
            CloudGameStartParam cloudGameStartParam2 = this.a.LJJJJ;
            if (cloudGameStartParam2 != null && (str2 = cloudGameStartParam2.LIZJ) != null) {
                str4 = str2;
            }
            bundle.putString("gameIcon", str4);
            if (str != null) {
                bundle.putString("deeplink", str);
            }
            if (bool != null) {
                bundle.putBoolean("isDowngrade", bool.booleanValue());
            }
            AnonymousClass1246 anonymousClass1246 = new AnonymousClass1246();
            anonymousClass1246.setArguments(bundle);
            this.d = anonymousClass1246;
            FragmentManager fragmentManager = this.e;
            if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.add(R.id.qa3, anonymousClass1246);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }
}
