package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit;

import X.AbstractC678040Qbv;
import X.C0FEA;
import X.C0XNL;
import X.C1435805cv;
import X.C1832960xgp;
import X.C397450FbQ;
import Y.ACListenerS29S1100000_2;
import Y.AObjectS326S0100000_36;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupSettingsRadioButtonGroup extends AbstractC678040Qbv {
    public Map<Integer, View> a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public CommonItemView e;

    private final RoundedLinearLayout getContentContainer() {
        return (RoundedLinearLayout) this.c.getValue();
    }

    private final ImImageView getNoticeIv() {
        return (ImImageView) this.d.getValue();
    }

    private final DmtTextView getTitleTv() {
        return (DmtTextView) this.b.getValue();
    }

    public final View E1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC678040Qbv, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.GroupSettingsRadioButtonGroup", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_entrylimit_GroupSettingsRadioButtonGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSettingsRadioButtonGroup(Context context) {
        super(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 380));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 378));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 379));
        View.inflate(getContext(), R.layout.__res_0x7f0d14f4, this);
    }

    public final void setSelectedView(CommonItemView commonItemView) {
        CharSequence textLeft;
        CommonItemView commonItemView2 = this.e;
        if (commonItemView2 != null) {
            commonItemView2.setRightIconRes(0);
        }
        CommonItemView commonItemView3 = this.e;
        StringBuilder sb = StringBuilderCache.get();
        CommonItemView commonItemView4 = this.e;
        CharSequence textLeft2 = null;
        if (commonItemView4 != null) {
            textLeft = commonItemView4.getTextLeft();
        } else {
            textLeft = null;
        }
        sb.append((Object) textLeft);
        sb.append(C0FEA.LIZ(R.string.__res_0x7f11455e));
        C1435805cv.LIZIZ(commonItemView3, StringBuilderCache.release(sb));
        this.e = commonItemView;
        if (commonItemView != null) {
            commonItemView.setRightIconRes(R.drawable.im_setting_list_selected);
        }
        CommonItemView commonItemView5 = this.e;
        StringBuilder sb2 = StringBuilderCache.get();
        CommonItemView commonItemView6 = this.e;
        if (commonItemView6 != null) {
            textLeft2 = commonItemView6.getTextLeft();
        }
        sb2.append((Object) textLeft2);
        sb2.append(C0FEA.LIZ(R.string.__res_0x7f114930));
        C1435805cv.LIZIZ(commonItemView5, StringBuilderCache.release(sb2));
    }

    @Override // X.AbstractC678040Qbv
    public final void D1(final C1832960xgp currentMenu, String conversationId, final Function3<? super C1832960xgp, ? super String, ? super Function0<Unit>, Unit> valueModifyListener, Function1<? super String, String> currentValueProvider, Function0<String> limitJsonStringProvider) {
        String strLIZIZ;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(currentMenu, "currentMenu");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(valueModifyListener, "valueModifyListener");
        Intrinsics.checkNotNullParameter(currentValueProvider, "currentValueProvider");
        Intrinsics.checkNotNullParameter(limitJsonStringProvider, "limitJsonStringProvider");
        getTitleTv().setText(currentMenu.LJI());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getContentContainer());
        String strLJ = currentMenu.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        Object objInvoke = ((AObjectS326S0100000_36) currentValueProvider).invoke(strLJ);
        List<C397450FbQ> listLJIIIIZZ = currentMenu.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            for (final C397450FbQ c397450FbQ : listLJIIIIZZ) {
                String strLIZIZ2 = null;
                final CommonItemView commonItemView = new CommonItemView(getContext(), null);
                if (c397450FbQ != null) {
                    strLIZIZ = c397450FbQ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                commonItemView.setLeftText(strLIZIZ);
                commonItemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent));
                if (c397450FbQ != null) {
                    strLIZJ = c397450FbQ.LIZJ();
                } else {
                    strLIZJ = null;
                }
                if (Intrinsics.areEqual(strLIZJ, objInvoke)) {
                    commonItemView.setRightIconRes(R.drawable.im_setting_list_selected);
                    setSelectedView(commonItemView);
                    StringBuilder sb = StringBuilderCache.get();
                    if (c397450FbQ != null) {
                        strLIZIZ2 = c397450FbQ.LIZIZ();
                    }
                    sb.append(strLIZIZ2);
                    sb.append(C0FEA.LIZ(R.string.__res_0x7f114930));
                    C1435805cv.LIZIZ(commonItemView, StringBuilderCache.release(sb));
                } else {
                    commonItemView.setRightIconRes(0);
                    StringBuilder sb2 = StringBuilderCache.get();
                    if (c397450FbQ != null) {
                        strLIZIZ2 = c397450FbQ.LIZIZ();
                    }
                    sb2.append(strLIZIZ2);
                    sb2.append(C0FEA.LIZ(R.string.__res_0x7f11455e));
                    C1435805cv.LIZIZ(commonItemView, StringBuilderCache.release(sb2));
                }
                getContentContainer().addView(commonItemView, new ConstraintLayout.LayoutParams(-1, UExKt.LIZIZ(52)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingsRadioButtonGroup$bindData$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, GroupSettingsRadioButtonGroup$bindData$1$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(GroupSettingsRadioButtonGroup$bindData$1$1 groupSettingsRadioButtonGroup$bindData$1$1, View view) {
                        String strLIZJ2;
                        String simpleName = null;
                        if (!Intrinsics.areEqual(groupSettingsRadioButtonGroup$bindData$1$1.a.e, commonItemView)) {
                            Function3<C1832960xgp, String, Function0<Unit>, Unit> function3 = valueModifyListener;
                            C1832960xgp c1832960xgp = currentMenu;
                            C397450FbQ c397450FbQ2 = c397450FbQ;
                            if (c397450FbQ2 != null) {
                                strLIZJ2 = c397450FbQ2.LIZJ();
                            } else {
                                strLIZJ2 = null;
                            }
                            function3.invoke(c1832960xgp, strLIZJ2, new ALambdaS533S0200000_8(groupSettingsRadioButtonGroup$bindData$1$1.a, commonItemView, 34));
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(System.currentTimeMillis());
                                sb3.append(",2,");
                                sb3.append(groupSettingsRadioButtonGroup$bindData$1$1.toString());
                                sb3.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb3.append(simpleName);
                                sb3.append(',');
                                sb3.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb3.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.GroupSettingsRadioButtonGroup$bindData$1$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_entrylimit_GroupSettingsRadioButtonGroup$bindData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        String strLJFF = currentMenu.LJFF();
        if (strLJFF != null) {
            getNoticeIv().setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getNoticeIv(), new ACListenerS29S1100000_2(this, strLJFF, 29));
        } else {
            getNoticeIv().setVisibility(8);
        }
    }
}
