package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC1652906Sm;
import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C12AD;
import X.C1791230wbW;
import X.C1921170zz6;
import X.C197347123a;
import X.C19758012Bz;
import X.C961500b1F;
import X.InterfaceC1652806Sl;
import X.InterfaceC197421125w;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.PerConfigProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes35.dex */
public final class ResolutionStrategyHelper extends AbstractC197420125v implements C12AD {
    public int c;
    public long d;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        C197347123a.LIZLLL("ResolutionStrategyHelper", "clear");
    }

    public final ResolutionInfoContext LJIIJ() {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
            return iXPlayApiForLiveLJFF.getResolutionInfoContext();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResolutionStrategyHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
    }

    public final void LJIIJJI(IXPlayApiForLive.IResolutionInfo iResolutionInfo) {
        Double dLJJJJZI;
        C19758012Bz c19758012BzLJJJJLI;
        PerConfigProvider perConfigProvider;
        C19758012Bz c19758012BzLJJJJLI2;
        PerConfigProvider perConfigProvider2;
        if (iResolutionInfo instanceof IXPlayApiForLive.VirtualResolutionInfo) {
            return;
        }
        int bitRate = (int) iResolutionInfo.getBitRate();
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c19758012BzLJJJJLI2 = interfaceC197421125w.LJJJJLI()) != null && (perConfigProvider2 = (PerConfigProvider) c19758012BzLJJJJLI2.LIZ(Reflection.getOrCreateKotlinClass(PerConfigProvider.class))) != null) {
            dLJJJJZI = perConfigProvider2.LJJJJZI();
        } else {
            dLJJJJZI = null;
        }
        if (bitRate > 0 && dLJJJJZI != null && dLJJJJZI.doubleValue() > 0.0d && dLJJJJZI.doubleValue() < 1.0d) {
            double dDoubleValue = bitRate * 8 * dLJJJJZI.doubleValue();
            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
            if (interfaceC197421125w2 != null && (c19758012BzLJJJJLI = interfaceC197421125w2.LJJJJLI()) != null && (perConfigProvider = (PerConfigProvider) c19758012BzLJJJJLI.LIZ(Reflection.getOrCreateKotlinClass(PerConfigProvider.class))) != null) {
                perConfigProvider.LJJJLZIJ((int) dDoubleValue, PerConfigProvider.SetBitrateFrom.Level);
            }
        }
    }

    @Override // X.C12AD
    public void onPerformanceEvent(C961500b1F event) {
        int iLIZJ;
        Integer numValueOf;
        boolean z;
        final Context context;
        IXPlayApiForLive.IResolutionInfo lowClosestResolutionInfo;
        final Context context2;
        ResolutionInfoContext resolutionInfoContextLJIIJ;
        IXPlayApiForLive.IResolutionInfo bigClosestResolutionInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        C1921170zz6 c1921170zz6 = C1921170zz6.LIZ;
        if (c1921170zz6.getValue().LIZJ() == 0) {
            iLIZJ = 15;
        } else {
            iLIZJ = c1921170zz6.getValue().LIZJ();
        }
        long j = this.d + 1;
        this.d = j;
        if (j % iLIZJ != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("drop event: ");
            sb.append(this.d);
            sb.append('/');
            sb.append(iLIZJ);
            C197347123a.LIZLLL("ResolutionStrategyHelper", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("event: ");
        sb2.append(event);
        sb2.append(" virtualType: ");
        ResolutionInfoContext resolutionInfoContextLJIIJ2 = LJIIJ();
        String name = null;
        if (resolutionInfoContextLJIIJ2 != null) {
            numValueOf = Integer.valueOf(resolutionInfoContextLJIIJ2.getVirtualType());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        C197347123a.LIZLLL("ResolutionStrategyHelper", StringBuilderCache.release(sb2));
        if (event.LIZIZ && event.LIZ) {
            ResolutionInfoContext resolutionInfoContextLJIIJ3 = LJIIJ();
            if (resolutionInfoContextLJIIJ3 != null && resolutionInfoContextLJIIJ3.getVirtualType() == 1) {
                if (this.a.LJIIZILJ.LJIIJ().LIZIZ() == 0 && (resolutionInfoContextLJIIJ = LJIIJ()) != null && (bigClosestResolutionInfo = resolutionInfoContextLJIIJ.getBigClosestResolutionInfo()) != null) {
                    ResolutionInfoContext resolutionInfoContextLJIIJ4 = LJIIJ();
                    if (resolutionInfoContextLJIIJ4 != null) {
                        resolutionInfoContextLJIIJ4.switchResolutionInfo(bigClosestResolutionInfo, false);
                    }
                    LJIIJJI(bigClosestResolutionInfo);
                    return;
                }
                return;
            }
            C197347123a.LIZLLL("ResolutionStrategyHelper", "drop event, 非自动模式下性能达标不处理");
            return;
        }
        ResolutionInfoContext resolutionInfoContextLJIIJ5 = LJIIJ();
        if (resolutionInfoContextLJIIJ5 != null && resolutionInfoContextLJIIJ5.getVirtualType() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.a.LJIIZILJ.LJIIJ().LIZIZ() != 0) {
                return;
            }
            ResolutionInfoContext resolutionInfoContextLJIIJ6 = LJIIJ();
            if (resolutionInfoContextLJIIJ6 != null) {
                lowClosestResolutionInfo = resolutionInfoContextLJIIJ6.getLowClosestResolutionInfo();
            } else {
                lowClosestResolutionInfo = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("lowClosest: ");
            if (lowClosestResolutionInfo != null) {
                name = lowClosestResolutionInfo.getName();
            }
            sb3.append(name);
            sb3.append(", gameScopeTipsCount: ");
            sb3.append(this.c);
            C197347123a.LIZLLL("ResolutionStrategyHelper", StringBuilderCache.release(sb3));
            if (lowClosestResolutionInfo != null) {
                ResolutionInfoContext resolutionInfoContextLJIIJ7 = LJIIJ();
                if (resolutionInfoContextLJIIJ7 != null) {
                    resolutionInfoContextLJIIJ7.switchResolutionInfo(lowClosestResolutionInfo, false);
                }
                LJIIJJI(lowClosestResolutionInfo);
                if (this.c < c1921170zz6.getValue().LJ()) {
                    final CloudGameDialogHelper cloudGameDialogHelper = this.a.LJ;
                    InterfaceC197421125w interfaceC197421125w = cloudGameDialogHelper.a.LIZ;
                    if (interfaceC197421125w != null && (context2 = interfaceC197421125w.context()) != null) {
                        AbstractC1652906Sm abstractC1652906Sm = new AbstractC1652906Sm(context2) { // from class: X.06Sr
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context2, null, 0);
                                Intrinsics.checkNotNullParameter(context2, "context");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ilf).setVisibility(8);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ill).setVisibility(8);
                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.imf);
                                textView.setText(R.string.__res_0x7f1134f3);
                                Intrinsics.checkNotNull(textView);
                                C19670511qu.LJI(textView, C826900WPd.LIZIZ(16.0f));
                            }

                            @Override // X.AbstractC1652906Sm, android.view.View
                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                if (boolValueOf != null) {
                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                            return zBooleanValue;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.g.cl.pag.CloudGameResolutionUpdateTips", "com_bytedance_gamecp_cloudgame_impl_page_CloudGameResolutionUpdateTips_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        };
                        abstractC1652906Sm.setAction(new InterfaceC1652806Sl() { // from class: X.126d
                            @Override // X.InterfaceC1652806Sl
                            public final void LIZ() {
                            }

                            @Override // X.InterfaceC1652806Sl
                            public final void onCloseClick() {
                                C197347123a.LIZLLL("CloudGameDialogHelper", "showAutoResolutionAdaptTip click show");
                                cloudGameDialogHelper.a.LJIJJLI.LJIIJ();
                            }

                            @Override // X.InterfaceC1652806Sl
                            public final void onShow() {
                                C124W c124wLIZJ;
                                C197347123a.LIZLLL("CloudGameDialogHelper", "showSwitchAutoResolutionTip show");
                                InterfaceC197421125w interfaceC197421125w2 = cloudGameDialogHelper.a.LIZ;
                                if (interfaceC197421125w2 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
                                    c124wLIZJ.LJJZZIII(cloudGameDialogHelper.LJIIJJI());
                                }
                            }
                        });
                        cloudGameDialogHelper.a.LJIJJLI.LJIILL(abstractC1652906Sm, 5000L, true, false, null);
                    }
                    this.c++;
                    return;
                }
                return;
            }
            return;
        }
        if (!c1921170zz6.getValue().LIZ()) {
            C197347123a.LIZLLL("ResolutionStrategyHelper", "enableAutoResolution: false");
            return;
        }
        int i = Sp.LIZIZ().getInt("key_cloud_game_resolution_tips_count", 0);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("showTipsCount: ");
        sb4.append(i);
        sb4.append(", gameScopeTipsCount: ");
        sb4.append(this.c);
        sb4.append(", limit: ");
        sb4.append(c1921170zz6.getValue());
        C197347123a.LIZLLL("ResolutionStrategyHelper", StringBuilderCache.release(sb4));
        if (this.c < c1921170zz6.getValue().LJ() && i < c1921170zz6.getValue().LIZLLL()) {
            final CloudGameDialogHelper cloudGameDialogHelper2 = this.a.LJ;
            final ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, 248);
            cloudGameDialogHelper2.getClass();
            InterfaceC197421125w interfaceC197421125w2 = cloudGameDialogHelper2.a.LIZ;
            if (interfaceC197421125w2 != null && (context = interfaceC197421125w2.context()) != null) {
                AbstractC1652906Sm abstractC1652906Sm2 = new AbstractC1652906Sm(context) { // from class: X.06Sp
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ilf)).setText(R.string.__res_0x7f1134f4);
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.imf)).setText(R.string.__res_0x7f1134f5);
                    }

                    @Override // X.AbstractC1652906Sm, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.g.cl.pag.CloudGameResolutionSwitchTips", "com_bytedance_gamecp_cloudgame_impl_page_CloudGameResolutionSwitchTips_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                abstractC1652906Sm2.setAction(new InterfaceC1652806Sl() { // from class: X.125t
                    @Override // X.InterfaceC1652806Sl
                    public final void onShow() {
                        C124W c124wLIZJ;
                        C197347123a.LIZLLL("CloudGameDialogHelper", "showSwitchAutoResolutionTip show");
                        InterfaceC197421125w interfaceC197421125w3 = cloudGameDialogHelper2.a.LIZ;
                        if (interfaceC197421125w3 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                            c124wLIZJ.LJJZZIII(cloudGameDialogHelper2.LJIIJJI());
                        }
                    }

                    @Override // X.InterfaceC1652806Sl
                    public final void onCloseClick() {
                        C124W c124wLIZJ;
                        C197347123a.LIZLLL("CloudGameDialogHelper", "showSwitchAutoResolutionTip click show");
                        cloudGameDialogHelper2.a.LJIJJLI.LJIIJ();
                        InterfaceC197421125w interfaceC197421125w3 = cloudGameDialogHelper2.a.LIZ;
                        if (interfaceC197421125w3 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                            c124wLIZJ.LJJZZI(cloudGameDialogHelper2.LJIIJJI(), "close");
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1652806Sl
                    public final void LIZ() throws JSONException {
                        IXPlayApiForLive iXPlayApiForLiveLJFF;
                        IXPlayApiForLive iXPlayApiForLiveLJFF2;
                        ResolutionInfoContext resolutionInfoContext;
                        List<IXPlayApiForLive.IResolutionInfo> supportResolutionInfos;
                        C124W c124wLIZJ;
                        InterfaceC197421125w interfaceC197421125w3 = cloudGameDialogHelper2.a.LIZ;
                        if (interfaceC197421125w3 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                            c124wLIZJ.LJJZZI(cloudGameDialogHelper2.LJIIJJI(), "switch");
                        }
                        InterfaceC197421125w interfaceC197421125w4 = cloudGameDialogHelper2.a.LIZ;
                        IXPlayApiForLive.IResolutionInfo iResolutionInfo = null;
                        if (interfaceC197421125w4 != null && (iXPlayApiForLiveLJFF2 = interfaceC197421125w4.LJFF()) != null && (resolutionInfoContext = iXPlayApiForLiveLJFF2.getResolutionInfoContext()) != null && (supportResolutionInfos = resolutionInfoContext.getSupportResolutionInfos()) != null) {
                            Iterator<T> it = supportResolutionInfos.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                IXPlayApiForLive.IResolutionInfo iResolutionInfo2 = (IXPlayApiForLive.IResolutionInfo) next;
                                if ((iResolutionInfo2 instanceof IXPlayApiForLive.VirtualResolutionInfo) && ((IXPlayApiForLive.VirtualResolutionInfo) iResolutionInfo2).getVirtualType() == 1) {
                                    iResolutionInfo = next;
                                    break;
                                }
                            }
                            iResolutionInfo = iResolutionInfo;
                        }
                        InterfaceC197421125w interfaceC197421125w5 = cloudGameDialogHelper2.a.LIZ;
                        if (interfaceC197421125w5 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w5.LJFF()) != null) {
                            iXPlayApiForLiveLJFF.switchResolution(iResolutionInfo);
                        }
                        cloudGameDialogHelper2.a.LJIJJLI.LJIIJ();
                        CloudGameFloatViewHelper cloudGameFloatViewHelper = cloudGameDialogHelper2.a.LIZJ;
                        KProperty<Object>[] kPropertyArr = CloudGameFloatViewHelper.z;
                        cloudGameFloatViewHelper.LJIJJ(0, true);
                        aLambdaS870S0100000_39.invoke();
                    }
                });
                cloudGameDialogHelper2.a.LJIJJLI.LJIILL(abstractC1652906Sm2, 5000L, true, false, null);
            }
            this.c++;
            C1791230wbW.LJI(Sp.LIZIZ(), i + 1, "key_cloud_game_resolution_tips_count");
        }
    }

    @Override // X.AbstractC197420125v
    public final void LJII(Integer num, String str, boolean z) {
        ResolutionInfoContext resolutionInfoContextLJIIJ = LJIIJ();
        if (resolutionInfoContextLJIIJ != null) {
            resolutionInfoContextLJIIJ.setEnableAutoResolution(C1921170zz6.LIZ.getValue().LIZ());
        }
    }
}
