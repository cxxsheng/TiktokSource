package com.ss.android.ugc.aweme.collection.collectfolder.ui;

import X.AbstractC1365120lWF;
import X.C0XUJ;
import X.C1365100lWD;
import X.C1381940lxN;
import X.C1396690mLA;
import X.C2045407t3;
import X.InterfaceC1381950lxO;
import X.InterfaceC1396700mLB;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import android.animation.TimeInterpolator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collection.collectfolder.ui.QuickCollectPopupWindowHorizontal;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.PanelParam;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class QuickCollectPopupWindowHorizontal extends BaseQuickCollectPopupWindow implements InterfaceC1381950lxO {
    public static final /* synthetic */ int r = 0;
    public SmartImageView j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8947m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final List<SmartImageView> q;

    @Override // X.C10GO
    public final void LIZ() {
        this.g = true;
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final boolean LJIIJ() {
        return true;
    }

    public final class AvatarViewHolder implements InterfaceC1396700mLB {
        public final ViewGroup LIZ;
        public FavoritesFolderInfo LIZIZ;
        public final SmartImageView LIZJ;
        public final TextView LIZLLL;
        public int LJ;
        public final /* synthetic */ QuickCollectPopupWindowHorizontal LJFF;

        @Override // X.InterfaceC1396700mLB
        public final SmartImageView LIZ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC1396700mLB
        public final View LIZIZ() {
            return this.LIZ;
        }

        public AvatarViewHolder(QuickCollectPopupWindowHorizontal quickCollectPopupWindowHorizontal, ViewGroup itemView) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.LJFF = quickCollectPopupWindowHorizontal;
            this.LIZ = itemView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m20);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.LIZJ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_y_res_0x7f0ab807);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.LIZLLL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.LJ = 10;
        }

        @Override // X.InterfaceC1396700mLB
        public final void LIZJ(C1396690mLA data, int i) {
            boolean z;
            String name;
            Intrinsics.checkNotNullParameter(data, "data");
            SmartImageView smartImageView = this.LIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS4S0300000_2(smartImageView, this.LJFF, this, 59));
            SmartImageView smartImageView2 = this.LIZJ;
            final QuickCollectPopupWindowHorizontal quickCollectPopupWindowHorizontal = this.LJFF;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(smartImageView2, new View.OnLongClickListener() { // from class: X.059W
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C059W.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C059W c059w, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c059w.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.collectfolder.ui.QuickCollectPopupWindowHorizontal$AvatarViewHolder$bindHolder$2", "com_ss_android_ugc_aweme_collection_collectfolder_ui_QuickCollectPopupWindowHorizontal$AvatarViewHolder$bindHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    QuickCollectPopupWindowHorizontal quickCollectPopupWindowHorizontal2 = quickCollectPopupWindowHorizontal;
                    List<SmartImageView> list = quickCollectPopupWindowHorizontal2.q;
                    QuickCollectPopupWindowHorizontal.AvatarViewHolder avatarViewHolder = this;
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        SmartImageView smartImageView3 = (SmartImageView) it.next();
                        if (Intrinsics.areEqual(smartImageView3, avatarViewHolder.LIZJ)) {
                            quickCollectPopupWindowHorizontal2.LJIILJJIL(smartImageView3);
                            quickCollectPopupWindowHorizontal2.j = smartImageView3;
                        }
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            SmartImageView smartImageView3 = this.LIZJ;
            LongTouchListener longTouchListener = new LongTouchListener(this.LIZJ, LivePhotoEditExperiments.DEFAULT, false, AFLambdaS356S0000000_4.get$arr$(205));
            longTouchListener.n = this.LJFF;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(smartImageView3, longTouchListener);
            int i2 = data.LIZIZ;
            this.LJ = i2;
            switch (i2) {
                case 10:
                    FavoritesFolderInfo favoritesFolderInfo = data.LIZ;
                    if (favoritesFolderInfo != null && favoritesFolderInfo.isFake()) {
                        this.LIZJ.setImageDrawable(this.LJFF.LJII());
                        break;
                    } else {
                        FavoritesFolderInfo favoritesFolderInfo2 = data.LIZ;
                        if (favoritesFolderInfo2 != null && favoritesFolderInfo2.isDefaultCover()) {
                            this.LIZJ.setImageDrawable(BaseQuickCollectPopupWindow.LJFF(11.0f, 8.0f, -1184275, 857085987, ContextCompat.getDrawable(this.LJFF.a.LIZ(), R.drawable.__res_0x7f082caa)));
                            break;
                        } else {
                            QuickCollectPopupWindowHorizontal quickCollectPopupWindowHorizontal2 = this.LJFF;
                            quickCollectPopupWindowHorizontal2.LJIIIZ(data, quickCollectPopupWindowHorizontal2.a.LIZ(), this.LIZJ, 8.0f);
                            break;
                        }
                    }
                    break;
                case 11:
                    this.LIZJ.setImageDrawable(BaseQuickCollectPopupWindow.LJFF(8.0f, 8.0f, -1184275, 857085987, ContextCompat.getDrawable(this.LJFF.a.LIZ(), R.drawable.__res_0x7f082b44)));
                    break;
                case 12:
                    QuickCollectPopupWindowHorizontal quickCollectPopupWindowHorizontal3 = this.LJFF;
                    if (quickCollectPopupWindowHorizontal3.b == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        SmartImageView smartImageView4 = this.LIZJ;
                        Drawable drawable = ContextCompat.getDrawable(quickCollectPopupWindowHorizontal3.a.LIZ(), R.drawable.__res_0x7f082e49);
                        quickCollectPopupWindowHorizontal3.getClass();
                        smartImageView4.setImageDrawable(BaseQuickCollectPopupWindow.LJFF(11.0f, 8.0f, 520093696, -1, drawable));
                    } else {
                        this.LIZJ.setImageDrawable(BaseQuickCollectPopupWindow.LJFF(11.0f, 8.0f, -1184275, 857085987, ContextCompat.getDrawable(quickCollectPopupWindowHorizontal3.a.LIZ(), R.drawable.__res_0x7f082e49)));
                    }
                    QuickCollectPopupWindowHorizontal quickCollectPopupWindowHorizontal4 = this.LJFF;
                    if (quickCollectPopupWindowHorizontal4.b == 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS40S0100000_2(quickCollectPopupWindowHorizontal4, 1598));
                        break;
                    }
                    break;
            }
            this.LIZJ.setTag(this);
            QuickCollectPopupWindowHorizontal quickCollectPopupWindowHorizontal5 = this.LJFF;
            TextView textView = this.LIZLLL;
            int i3 = this.LJ;
            FavoritesFolderInfo favoritesFolderInfo3 = data.LIZ;
            if (favoritesFolderInfo3 != null) {
                name = favoritesFolderInfo3.getName();
            } else {
                name = null;
            }
            quickCollectPopupWindowHorizontal5.LJIILL(i3, textView, name, false);
            this.LIZIZ = data.LIZ;
        }
    }

    @Override // X.C10GO
    public final void dismiss() {
        PopupWindow popupWindow = this.c;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
    }

    public final View LJIIL() {
        return (View) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final PopupWindow LIZLLL() {
        return new C1365100lWD(this, LayoutInflater.from(this.a.LIZ()).inflate(R.layout.__res_0x7f0d2a81, (ViewGroup) null));
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final Drawable LJII() {
        return BaseQuickCollectPopupWindow.LJFF(11.0f, 8.0f, -1184275, 857085987, ContextCompat.getDrawable(this.a.LIZ(), R.drawable.__res_0x7f082f0c));
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final void LJIIIIZZ() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{-424233290, -221854010});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TL_BR);
        gradientDrawable.setCornerRadius(PandaViewUtils.LJIIL(100.0f));
        gradientDrawable.setStroke(PandaViewUtils.LJIIL(0.5f), 352321535);
        View viewLJIIL = LJIIL();
        if (viewLJIIL != null) {
            viewLJIIL.setBackgroundDrawable(gradientDrawable);
        }
        PopupWindow popupWindow = this.c;
        if (popupWindow != null) {
            popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.05Nl
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    this.a.h.invoke();
                    QuickCollectPopupWindowHorizontal quickCollectPopupWindowHorizontal = this.a;
                    if (!quickCollectPopupWindowHorizontal.d && !quickCollectPopupWindowHorizontal.g) {
                        quickCollectPopupWindowHorizontal.a.LIZLLL().invoke(this.a.c, 3, null);
                    } else {
                        quickCollectPopupWindowHorizontal.a.LIZLLL().invoke(null, -1, null);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final InterfaceC1396700mLB LJ() throws Throwable {
        boolean z;
        ViewGroup viewGroup;
        if (this.b == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.LIZ()), R.layout.__res_0x7f0d2b26, (ViewGroup) this.o.getValue(), false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            UtilsKt.LJI(PandaViewUtils.LJIIL(56.0f), viewGroup);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1_y_res_0x7f0ab807);
            if (textView != null) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                layoutParams.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                textView.setTextColor(-15329245);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jqf);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams.setMargins(0, 0, 0, 0);
                marginLayoutParams.height = PandaViewUtils.LJIIL(56.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(PandaViewUtils.LJIIL(16.0f), 0, PandaViewUtils.LJIIL(16.0f), 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.LIZ()), R.layout.__res_0x7f0d2a82, (ViewGroup) this.o.getValue(), false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        }
        return new AvatarViewHolder(this, viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x019c  */
    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.collection.collectfolder.ui.QuickCollectPopupWindowHorizontal.LJIIJJI():void");
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final void LIZIZ(FrameLayout.LayoutParams params) {
        View contentView;
        Intrinsics.checkNotNullParameter(params, "params");
        PopupWindow popupWindow = this.c;
        if (popupWindow != null) {
            contentView = popupWindow.getContentView();
        } else {
            contentView = null;
        }
        Intrinsics.checkNotNull(contentView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((ViewGroup) contentView).addView(this.e, params);
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final void LIZJ(InterfaceC1396700mLB holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ViewGroup viewGroup = (ViewGroup) this.o.getValue();
        if (viewGroup != null) {
            viewGroup.addView(holder.LIZIZ());
        }
        SmartImageView smartImageViewLIZ = holder.LIZ();
        if (smartImageViewLIZ != null) {
            ((ArrayList) this.q).add(smartImageViewLIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickCollectPopupWindowHorizontal(PanelParam param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 216));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 218));
        this.f8947m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 217));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 213));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 214));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 215));
        this.q = new ArrayList();
    }

    @Override // X.InterfaceC1381950lxO
    public void onCoverTouchEvent(MotionEvent motionEvent) {
        SmartImageView smartImageView;
        Integer numValueOf;
        SmartImageView smartImageView2;
        int rawX;
        int rawY;
        int i;
        if (this.b == 0) {
            return;
        }
        Iterator it = ((ArrayList) this.q).iterator();
        while (true) {
            if (it.hasNext()) {
                smartImageView = (SmartImageView) it.next();
                int[] iArr = {0, 0};
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(smartImageView, iArr);
                if (motionEvent != null) {
                    rawX = (int) motionEvent.getRawX();
                    rawY = (int) motionEvent.getRawY();
                } else {
                    rawX = 0;
                    rawY = 0;
                }
                int i2 = iArr[0];
                if (rawX > i2 && rawX < i2 + smartImageView.getWidth() && rawY > (i = iArr[1]) && rawY < i + smartImageView.getHeight()) {
                    break;
                }
            } else {
                smartImageView = null;
                break;
            }
        }
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 2) {
                if (smartImageView != null) {
                    smartImageView.setSelected(true);
                }
                if (!Intrinsics.areEqual(this.j, smartImageView) && (smartImageView2 = this.j) != null) {
                    smartImageView2.setSelected(false);
                }
                if (smartImageView != null && !Intrinsics.areEqual(this.j, smartImageView)) {
                    C1381940lxN.LIZ(this.a.LIZ());
                    LJIILJJIL(smartImageView);
                } else if (this.j != null && smartImageView == null) {
                    LJIILJJIL(null);
                }
            } else if (numValueOf.intValue() == 1) {
                if (smartImageView != null) {
                    smartImageView.setSelected(false);
                    LJIILIIL(smartImageView, true);
                }
            } else if (numValueOf.intValue() == 3 && smartImageView != null) {
                smartImageView.setSelected(false);
            }
        }
        this.j = smartImageView;
    }

    public final void LJIILJJIL(View view) {
        String name;
        AvatarViewHolder avatarViewHolder;
        AvatarViewHolder avatarViewHolder2;
        Iterator it = ((ArrayList) this.q).iterator();
        while (true) {
            name = null;
            if (!it.hasNext()) {
                break;
            }
            Object tag = ((View) it.next()).getTag();
            if ((tag instanceof AvatarViewHolder) && (avatarViewHolder2 = (AvatarViewHolder) tag) != null) {
                ViewGroup viewGroup = avatarViewHolder2.LIZ;
                int iDp2px = DuxUnitExtensionKt.dp2px(48);
                int iDp2px2 = DuxUnitExtensionKt.dp2px(80);
                Intrinsics.checkNotNullParameter(viewGroup, "<this>");
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                layoutParams.width = iDp2px;
                layoutParams.height = iDp2px2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                SmartImageView smartImageView = avatarViewHolder2.LIZJ;
                int iDp2px3 = DuxUnitExtensionKt.dp2px(48);
                Intrinsics.checkNotNullParameter(smartImageView, "<this>");
                ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                layoutParams2.height = iDp2px3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
                if (view != null) {
                    avatarViewHolder2.LIZLLL.animate().alpha(0.0f).setDuration(100L).start();
                } else {
                    TextView textView = avatarViewHolder2.LIZLLL;
                    int i = avatarViewHolder2.LJ;
                    FavoritesFolderInfo favoritesFolderInfo = avatarViewHolder2.LIZIZ;
                    if (favoritesFolderInfo != null) {
                        name = favoritesFolderInfo.getName();
                    }
                    LJIILL(i, textView, name, false);
                    avatarViewHolder2.LIZLLL.animate().alpha(1.0f).setDuration(100L).start();
                }
            }
        }
        if (view != null) {
            Object tag2 = view.getTag();
            if ((tag2 instanceof AvatarViewHolder) && (avatarViewHolder = (AvatarViewHolder) tag2) != null) {
                ViewGroup viewGroup2 = avatarViewHolder.LIZ;
                int iDp2px4 = DuxUnitExtensionKt.dp2px(64);
                int iDp2px5 = DuxUnitExtensionKt.dp2px(88);
                Intrinsics.checkNotNullParameter(viewGroup2, "<this>");
                ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
                layoutParams3.width = iDp2px4;
                layoutParams3.height = iDp2px5;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams3);
                SmartImageView smartImageView2 = avatarViewHolder.LIZJ;
                int iDp2px6 = DuxUnitExtensionKt.dp2px(64);
                Intrinsics.checkNotNullParameter(smartImageView2, "<this>");
                ViewGroup.LayoutParams layoutParams4 = smartImageView2.getLayoutParams();
                layoutParams4.height = iDp2px6;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams4);
                TextView textView2 = avatarViewHolder.LIZLLL;
                int i2 = avatarViewHolder.LJ;
                FavoritesFolderInfo favoritesFolderInfo2 = avatarViewHolder.LIZIZ;
                if (favoritesFolderInfo2 != null) {
                    name = favoritesFolderInfo2.getName();
                }
                LJIILL(i2, textView2, name, true);
                avatarViewHolder.LIZLLL.animate().alpha(1.0f).setDuration(100L).start();
                C2045407t3.LIZ(avatarViewHolder.LIZLLL, new ALambdaS554S0200000_29(this, avatarViewHolder, 31));
            }
        }
        ViewGroup viewGroup3 = (ViewGroup) this.k.getValue();
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.setInterpolator((TimeInterpolator) new C0XUJ(0.79f));
        autoTransition.setDuration(497L);
        autoTransition.excludeTarget(DuxTextView.class, true);
        autoTransition.excludeTarget((View) this.p.getValue(), true);
        TransitionManager.beginDelayedTransition(viewGroup3, autoTransition);
    }

    public final void LJIILIIL(SmartImageView smartImageView, boolean z) {
        AvatarViewHolder avatarViewHolder;
        AbstractC1365120lWF abstractC1365120lWF;
        C1381940lxN.LIZ(this.a.LIZ());
        PopupWindow popupWindow = this.c;
        if ((popupWindow instanceof AbstractC1365120lWF) && (abstractC1365120lWF = (AbstractC1365120lWF) popupWindow) != null) {
            abstractC1365120lWF.LIZ();
        }
        if (this.a.LIZJ() == null) {
        }
        Object tag = smartImageView.getTag();
        if (tag instanceof AvatarViewHolder) {
            avatarViewHolder = (AvatarViewHolder) tag;
        } else {
            avatarViewHolder = null;
        }
        this.d = true;
        if (avatarViewHolder == null) {
            return;
        }
        switch (avatarViewHolder.LJ) {
            case 10:
                this.a.LIZLLL().invoke(this.c, 10, avatarViewHolder.LIZIZ);
                break;
            case 11:
                this.a.LIZLLL().invoke(this.c, 11, null);
                break;
            case 12:
                this.a.LIZLLL().invoke(this.c, 12, null);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.CharSequence] */
    public final void LJIILL(int i, TextView textView, String str, boolean z) {
        int i2;
        if (this.b == 0) {
            textView.setText(str);
            return;
        }
        if (z) {
            i2 = 88;
        } else {
            i2 = 43;
        }
        UtilsKt.LJIIIIZZ(textView, DuxUnitExtensionKt.dp2px(i2));
        if (i != 11 && i != 12) {
            textView.setText(str);
            return;
        }
        if (!z) {
            if (str != 0) {
                str = str.subSequence(0, Math.min(2, str.length()));
            } else {
                str = 0;
            }
        }
        textView.setText(str);
    }
}
