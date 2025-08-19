package com.ss.android.ugc.aweme.story.next;

import X.C0R1F;
import X.C0R50;
import X.C0R5J;
import X.C0R5P;
import X.C0RE4;
import X.C1015860cQv;
import X.C1339120kqJ;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C701330RWe;
import X.C703930Rca;
import X.InterfaceC685010QnA;
import X.InterfaceC688630Qt0;
import X.InterfaceC690560Qw7;
import X.InterfaceC694960R7r;
import X.InterfaceC699710RPy;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.settings.TemplateFollowupSupportShoot;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.property.VideoToPicResetProgress;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.MVDataConfigCompat;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.creationflow.RecordStage;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.MVDataConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InfiniQuickShootRecordNextAction extends QuickShootRecordNextAction {
    public final FragmentActivity D;
    public final LifecycleOwner E;
    public final InterfaceC690560Qw7 F;
    public final AwemeRecordControlComponent G;
    public final C0R1F H;
    public final InterfaceC685010QnA I;

    /* renamed from: J, reason: collision with root package name */
    public final ShortVideoContext f12872J;

    @Override // com.ss.android.ugc.aweme.story.next.QuickShootRecordNextAction, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.story.next.QuickShootRecordNextAction, X.C0R5G
    public final void LIZIZ(C0R5P event) {
        boolean z;
        boolean z2;
        InterfaceC685010QnA interfaceC685010QnA;
        MVDataConfig mvData;
        MVDataConfigCompat mVDataConfigCompat;
        Object obj;
        Boolean bool;
        DataConfig dataConfig;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        System.currentTimeMillis();
        ShortVideoContext shortVideoContext = this.f12872J;
        String str = shortVideoContext.F;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        String contentType = this.f12872J.getEditReportModel().getContentType();
        if (contentType != null) {
            str2 = contentType;
        }
        EditorMobHelper.LIZJ(str, shootWay, str2, "quick_shoot");
        if (this.i.Yk1()) {
            this.G.getClass();
            C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "QuickShootRecordNextAction", "doGoNext has already go next");
            C0R5J c0r5j = event.LIZIZ;
            if (c0r5j != null) {
                c0r5j.LIZ(-1);
                return;
            }
            return;
        }
        IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
        if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null && iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.xRtcSDKAbilityService() != null && XrtcProxyServiceImpl.LJJIJ().LJIIIIZZ()) {
            this.G.getClass();
            C0R1F c0r1f = this.H;
            if (c0r1f != null) {
                c0r1f.Da(false);
            }
            C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "QuickShootRecordNextAction", "doGoNext voipCallHasAccept");
            C0R5J c0r5j2 = event.LIZIZ;
            if (c0r5j2 != null) {
                c0r5j2.LIZ(-2);
                return;
            }
            return;
        }
        this.i.Zk1("InfiniQuickShootRecordNextAction#doGoNext", true);
        if (C701330RWe.LJJIJIIJI(this.f12872J)) {
            C1015860cQv.LIZ(((C703930Rca) this.h).getCkCameraViewLikeFunction().getView(), "entrance_ecommerce_gift", "a1128.b27683.c9191.d77811", "0");
        }
        long j = this.i.a.b.i;
        long jLJFF = C0RE4.LJFF(this.f12872J.U6);
        if ((C701330RWe.LJJIJIIJI(this.f12872J) && j < 1000) || (jLJFF > 0 && j < jLJFF)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            FragmentActivity fragmentActivity = this.D;
            if (jLJFF > 0) {
                String string2 = C2317371Fga.LIZ.getString(R.string.__res_0x7f1121f4);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                string = String.format(string2, Arrays.copyOf(new Object[]{Long.valueOf(jLJFF / 1000)}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            } else {
                string = C2317371Fga.LIZ.getString(R.string.__res_0x7f1121f3);
                Intrinsics.checkNotNull(string);
            }
            CreativeStyleToastFactory.LIZJ(fragmentActivity, string);
            C0R50 c0r50 = new C0R50("do go next");
            c0r50.LIZ = 3;
            AwemeRecordControlComponent awemeRecordControlComponent = this.G;
            Intrinsics.checkNotNull(c0r50);
            awemeRecordControlComponent.iE0(c0r50);
            this.G.uO(true, false);
            this.i.Zk1("InfiniQuickShootRecordNextAction#isIMEcommerceStoryType", false);
            this.G.getClass();
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doGoNext recordLength:");
            sb.append(j);
            sb.append(" too short, reshoot");
            C1G59.LJIILJJIL(c1339120kqJ, "QuickShootRecordNextAction", StringBuilderCache.release(sb));
            C0R5J c0r5j3 = event.LIZIZ;
            if (c0r5j3 != null) {
                c0r5j3.LIZ(-3);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(event.LIZ, "quick_shoot_take_photo") && !Intrinsics.areEqual(event.LIZ, "quick_shoot_take_photo_overlap")) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean zLJJIIJ = C0RE4.LJJIIJ(this.f12872J);
        if (z2 && zLJJIIJ) {
            LJIIIZ();
            this.F.D40();
            this.G.getClass();
            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doGoNext recordLength:");
            sb2.append(j);
            sb2.append(" too short, take photo");
            C1G59.LJIILJJIL(c1339120kqJ2, "QuickShootRecordNextAction", StringBuilderCache.release(sb2));
            C0R5J c0r5j4 = event.LIZIZ;
            if (c0r5j4 != null) {
                c0r5j4.LIZ(-4);
                return;
            }
            return;
        }
        if (TemplateFollowupSupportShoot.LIZ() && zLJJIIJ) {
            ShortVideoContext shortVideoContext2 = this.f12872J;
            Intrinsics.checkNotNullParameter(shortVideoContext2, "<this>");
            Creation creation = shortVideoContext2.U6;
            if (creation != null && (dataConfig = creation.getDataConfig()) != null) {
                mvData = dataConfig.getMvData();
            } else {
                mvData = null;
            }
            if ((mvData instanceof MVDataConfigCompat) && (mVDataConfigCompat = (MVDataConfigCompat) mvData) != null) {
                Map<String, Object> commenParams = mVDataConfigCompat.getCommenParams();
                if (commenParams != null) {
                    obj = commenParams.get("extra_template_followup_support_video_to_image");
                } else {
                    obj = null;
                }
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && bool.booleanValue() && j < 1000) {
                    LJIIIZ();
                    this.F.D40();
                    this.G.getClass();
                    C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("doGoNext recordLength:");
                    sb3.append(j);
                    sb3.append(" too short, take photo");
                    C1G59.LJIILJJIL(c1339120kqJ3, "QuickShootRecordNextAction", StringBuilderCache.release(sb3));
                    C0R5J c0r5j5 = event.LIZIZ;
                    if (c0r5j5 != null) {
                        c0r5j5.LIZ(-4);
                        return;
                    }
                    return;
                }
            }
        }
        if ((j < 1000 || C701330RWe.LJJLIIIJILLIZJL(this.f12872J)) && LJII() != null) {
            if (zLJJIIJ) {
                InterfaceC699710RPy interfaceC699710RPyLJLIIIL = C2268221DjV.LIZ().LJLIIIL();
                ShortVideoContext shortVideoContext3 = this.f12872J;
                InterfaceC688630Qt0 interfaceC688630Qt0LJII = LJII();
                Intrinsics.checkNotNull(interfaceC688630Qt0LJII);
                if (interfaceC699710RPyLJLIIIL.LJII(shortVideoContext3, interfaceC688630Qt0LJII.getCurrentEffect())) {
                    if (((Boolean) VideoToPicResetProgress.LIZ.getValue()).booleanValue() && event.LIZJ && (interfaceC685010QnA = this.I) != null) {
                        interfaceC685010QnA.Da(C701330RWe.LJJJJ(this.f12872J));
                        this.G.getClass();
                        this.i.Zk1("InfiniQuickShootRecordNextAction#doGoNext", false);
                        C1339120kqJ c1339120kqJ4 = C1339120kqJ.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("doGoNext recordLength:");
                        sb4.append(j);
                        sb4.append(" camera didn`t startPreView, can`t shotScreen, resetProgress");
                        C1G59.LJIILJJIL(c1339120kqJ4, "QuickShootRecordNextAction", StringBuilderCache.release(sb4));
                        C0R5J c0r5j6 = event.LIZIZ;
                        if (c0r5j6 != null) {
                            c0r5j6.LIZ(-4);
                            return;
                        }
                        return;
                    }
                    LJIIIZ();
                    this.F.D40();
                    this.G.getClass();
                    C1339120kqJ c1339120kqJ5 = C1339120kqJ.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("doGoNext recordLength:");
                    sb5.append(j);
                    sb5.append(" too short, not support photo");
                    C1G59.LJIILJJIL(c1339120kqJ5, "QuickShootRecordNextAction", StringBuilderCache.release(sb5));
                    C0R5J c0r5j7 = event.LIZIZ;
                    if (c0r5j7 != null) {
                        c0r5j7.LIZ(-4);
                        return;
                    }
                    return;
                }
            }
            CreativeStyleToastFactory.LIZJ(this.D, C2317371Fga.LIZ.getString(R.string.__res_0x7f1121f3));
            C0R50 c0r502 = new C0R50("do go next");
            c0r502.LIZ = 3;
            AwemeRecordControlComponent awemeRecordControlComponent2 = this.G;
            Intrinsics.checkNotNull(c0r502);
            awemeRecordControlComponent2.iE0(c0r502);
            this.G.uO(true, false);
            this.i.Zk1("InfiniQuickShootRecordNextAction#tooShort", false);
            this.G.getClass();
            C1339120kqJ c1339120kqJ6 = C1339120kqJ.LIZIZ;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("doGoNext recordLength:");
            sb6.append(j);
            sb6.append(" too short");
            C1G59.LJIILJJIL(c1339120kqJ6, "QuickShootRecordNextAction", StringBuilderCache.release(sb6));
            C0R5J c0r5j8 = event.LIZIZ;
            if (c0r5j8 != null) {
                c0r5j8.LIZ(-5);
                return;
            }
            return;
        }
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            InterfaceC694960R7r interfaceC694960R7r = (InterfaceC694960R7r) it.next();
            if (interfaceC694960R7r.LIZ(event)) {
                this.i.Zk1("InfiniQuickShootRecordNextAction#intercept", false);
                C1339120kqJ c1339120kqJ7 = C1339120kqJ.LIZIZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("doGoNext intercepted by ");
                sb7.append(interfaceC694960R7r.getClass().getName());
                C1G59.LJIILJJIL(c1339120kqJ7, "QuickShootRecordNextAction", StringBuilderCache.release(sb7));
                C0R5J c0r5j9 = event.LIZIZ;
                if (c0r5j9 != null) {
                    c0r5j9.LIZ(-6);
                    return;
                }
                return;
            }
        }
        CreativeMonitorExperiment.LJII("tool_performance_record_next", new ALambdaS900S0100000_16(this, 884));
        this.l = System.currentTimeMillis();
        C0R5J c0r5j10 = event.LIZIZ;
        if (c0r5j10 != null) {
            c0r5j10.LIZ(1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniQuickShootRecordNextAction(ObjectContainer diContainer, FragmentActivity activity, LifecycleOwner inLifecycleOwner, InterfaceC690560Qw7 cameraApiComponent, AwemeRecordControlComponent recordControlCoreComponent, C0R1F c0r1f, InterfaceC685010QnA interfaceC685010QnA, ShortVideoContext shortVideoContext, RecordStage stage) {
        super(diContainer, activity, cameraApiComponent, recordControlCoreComponent, c0r1f, shortVideoContext, stage);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(inLifecycleOwner, "inLifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(recordControlCoreComponent, "recordControlCoreComponent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.D = activity;
        this.E = inLifecycleOwner;
        this.F = cameraApiComponent;
        this.G = recordControlCoreComponent;
        this.H = c0r1f;
        this.I = interfaceC685010QnA;
        this.f12872J = shortVideoContext;
    }
}
