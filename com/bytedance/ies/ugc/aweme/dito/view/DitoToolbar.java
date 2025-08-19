package com.bytedance.ies.ugc.aweme.dito.view;

import X.C0XNL;
import X.C1002260c4z;
import X.C1111104Gc;
import X.C1220130hkO;
import X.C835670Wja;
import X.C928803dL;
import X.C929203dP;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoIconData;
import com.bytedance.ies.ugc.aweme.dito.data.DitoImageTextData;
import com.bytedance.ies.ugc.aweme.dito.data.DitoTextData;
import com.bytedance.ies.ugc.aweme.dito.data.DitoToolbarStyle;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.ies.ugc.aweme.dito.utils.PoiCollectLargeFontModeUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class DitoToolbar extends BaseDitoView<C928803dL> {
    public Map<Integer, View> v;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d28d3, this);
        getDataCenter().LJJJJZ(1, "dito_toolbar_update").observe(this, new C929203dP(new ALambdaS907S0100000_23(this, 18)));
        EventBus.getDefault().register(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        DitoToolbarData ditoToolbarDataLIZJ;
        String content;
        DitoTextData text;
        super.LJJJJI();
        C928803dL model = getModel();
        if (model != null && (ditoToolbarDataLIZJ = model.LIZJ()) != null) {
            int i = 0;
            if (ditoToolbarDataLIZJ.getBackGround() == null) {
                LJJJJZI(R.id.v3q).setBackgroundColor(0);
            } else {
                Integer numLJ = DitoUIUtils.LJ(DitoUIUtils.INSTANCE, ditoToolbarDataLIZJ.getBackGround());
                if (numLJ != null) {
                    LJJJJZI(R.id.v3q).setBackgroundColor(numLJ.intValue());
                }
            }
            TextView textView = (TextView) LJJJJZI(R.id.title);
            if (PoiCollectLargeFontModeUtil.LIZ()) {
                C1111104Gc.LIZJ(textView, 17.0f);
            }
            DitoImageTextData title = ditoToolbarDataLIZJ.getTitle();
            if (title == null || (text = title.getText()) == null || (content = text.getContent()) == null) {
                content = "";
            }
            textView.setText(content);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LJJJJZI(R.id.lnf));
            List<DitoImageTextData> leftContainer = ditoToolbarDataLIZJ.getLeftContainer();
            if (leftContainer != null) {
                for (DitoImageTextData ditoImageTextData : leftContainer) {
                    ViewGroup viewGroup = (ViewGroup) LJJJJZI(R.id.lnf);
                    View view = new View(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(DimensUtilKt.LIZ(16), 0));
                    viewGroup.addView(view);
                    ((ViewGroup) LJJJJZI(R.id.lnf)).addView(LJJJLL(ditoImageTextData));
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LJJJJZI(R.id.r5__res_0x7f0a77b1));
            List<DitoImageTextData> rightContainer = ditoToolbarDataLIZJ.getRightContainer();
            if (rightContainer != null) {
                Iterator<T> it = rightContainer.iterator();
                while (it.hasNext()) {
                    ((ViewGroup) LJJJJZI(R.id.r5__res_0x7f0a77b1)).addView(LJJJLL((DitoImageTextData) it.next()));
                    ViewGroup viewGroup2 = (ViewGroup) LJJJJZI(R.id.r5__res_0x7f0a77b1);
                    View view2 = new View(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(DimensUtilKt.LIZ(16), 0));
                    viewGroup2.addView(view2);
                }
            }
            View viewLJJJJZI = LJJJJZI(R.id.line);
            if (!ditoToolbarDataLIZJ.getShouldShowLine()) {
                i = 8;
            }
            viewLJJJJZI.setVisibility(i);
            if (!Intrinsics.areEqual(ditoToolbarDataLIZJ.getNotFitStatusBar(), ProfileManager.VERSION)) {
                C1220130hkO.LIZLLL(LJJJJZI(R.id.status_bar));
            }
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.03gU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewLJJJJZI2;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    if (this.a.LJJJJZI(R.id.r5__res_0x7f0a77b1).getWidth() > this.a.LJJJJZI(R.id.lnf).getWidth()) {
                        viewLJJJJZI2 = this.a.LJJJJZI(R.id.r5__res_0x7f0a77b1);
                    } else {
                        viewLJJJJZI2 = this.a.LJJJJZI(R.id.lnf);
                    }
                    int width = viewLJJJJZI2.getWidth();
                    View viewLJJJJZI3 = this.a.LJJJJZI(R.id.vx1);
                    ViewGroup.LayoutParams layoutParams = this.a.LJJJJZI(R.id.vx1).getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.setMargins(width, 0, width, 0);
                        marginLayoutParams2 = marginLayoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJJJZI3, marginLayoutParams2);
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onStatusBar(C1002260c4z event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1220130hkO.LIZLLL(LJJJJZI(R.id.status_bar));
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.dit40", "com_bytedance_ies_ugc_aweme_dito_view_DitoToolbar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final View LJJJLL(DitoImageTextData ditoImageTextData) {
        Drawable drawableLIZ;
        String color;
        String content;
        String content2;
        int type = ditoImageTextData.getType();
        if (type != 0) {
            String str = "";
            if (type != 1) {
                if (type != 2) {
                    return new View(getContext());
                }
                LinearLayout linearLayout = new LinearLayout(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-2, -2));
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                RemoteImageView remoteImageView = new RemoteImageView(linearLayout.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, new FrameLayout.LayoutParams(PoiCollectLargeFontModeUtil.LIZIZ(20), PoiCollectLargeFontModeUtil.LIZIZ(20)));
                LJJJLIIL(remoteImageView, ditoImageTextData);
                linearLayout.addView(remoteImageView);
                DmtTextView dmtTextView = new DmtTextView(linearLayout.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new FrameLayout.LayoutParams(-2, DimensUtilKt.LIZ(24)));
                if (PoiCollectLargeFontModeUtil.LIZ()) {
                    C1111104Gc.LIZJ(dmtTextView, 10.0f);
                } else {
                    dmtTextView.setTextSize(10.0f);
                }
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getContext().getResources(), R.color.TextPrimary));
                DitoTextData text = ditoImageTextData.getText();
                if (text != null && (content2 = text.getContent()) != null) {
                    str = content2;
                }
                dmtTextView.setText(str);
                linearLayout.addView(dmtTextView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS18S0200000_4(this, ditoImageTextData, 52));
                return linearLayout;
            }
            DmtTextView dmtTextView2 = new DmtTextView(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, new FrameLayout.LayoutParams(-2, DimensUtilKt.LIZ(28)));
            dmtTextView2.setGravity(17);
            if (PoiCollectLargeFontModeUtil.LIZ()) {
                C1111104Gc.LIZJ(dmtTextView2, 15.0f);
            } else {
                dmtTextView2.setTextSize(15.0f);
            }
            DitoTextData text2 = ditoImageTextData.getText();
            if (text2 != null && (content = text2.getContent()) != null) {
                str = content;
            }
            dmtTextView2.setText(str);
            DitoTextData text3 = ditoImageTextData.getText();
            if (text3 != null && (color = text3.getColor()) != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView2.getContext().getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(dmtTextView2.getContext().getResources(), color, "color", dmtTextView2.getContext().getPackageName())));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS18S0200000_4(this, ditoImageTextData, 51));
            DitoToolbarStyle style = ditoImageTextData.getStyle();
            if (style == null) {
                return dmtTextView2;
            }
            try {
                drawableLIZ = C835670Wja.LIZ(new ALambdaS493S0200000_20(style, dmtTextView2, 33));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.dit40", "seba", "java/lang/Exception", ProfileManager.VERSION);
                drawableLIZ = null;
            }
            dmtTextView2.setBackground(drawableLIZ);
            return dmtTextView2;
        }
        RemoteImageView remoteImageView2 = new RemoteImageView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, new FrameLayout.LayoutParams(PoiCollectLargeFontModeUtil.LIZIZ(24), PoiCollectLargeFontModeUtil.LIZIZ(24)));
        LJJJLIIL(remoteImageView2, ditoImageTextData);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, new ACListenerS18S0200000_4(this, ditoImageTextData, 50));
        return remoteImageView2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static void LJJJLIIL(RemoteImageView imageView, DitoImageTextData ditoImageTextData) {
        String imageType;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (ditoImageTextData == null) {
            return;
        }
        DitoIconData icon = ditoImageTextData.getIcon();
        UrlModel imageUrl = null;
        if (icon != null && (imageType = icon.getImageType()) != null) {
            switch (imageType.hashCode()) {
                case -1685625856:
                    if (imageType.equals("X_ICON")) {
                        imageView.setActualImageResource(R.drawable.__res_0x7f084d90);
                        return;
                    }
                    break;
                case -1273654023:
                    if (imageType.equals("SHARE_ICON")) {
                        imageView.setActualImageResource(R.drawable.__res_0x7f084d8c);
                        return;
                    }
                    break;
                case -1215268081:
                    if (imageType.equals("ARROW_ICON")) {
                        imageView.setActualImageResource(R.drawable.__res_0x7f084d83);
                        return;
                    }
                    break;
                case -733163150:
                    if (imageType.equals("NAVI_ICON")) {
                        imageView.setActualImageResource(R.drawable.__res_0x7f084d86);
                        return;
                    }
                    break;
                case 334268195:
                    if (imageType.equals("MORE_ICON")) {
                        imageView.setActualImageResource(R.drawable.__res_0x7f084d85);
                        return;
                    }
                    break;
            }
        }
        if (imageView.getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams(0, 0));
        }
        if (ditoImageTextData.getHeight() > 0) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Lazy lazy = PoiCollectLargeFontModeUtil.LIZ;
            layoutParams.height = PoiCollectLargeFontModeUtil.LIZIZ(ditoImageTextData.getHeight());
        }
        if (ditoImageTextData.getWidth() > 0) {
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            Lazy lazy2 = PoiCollectLargeFontModeUtil.LIZ;
            layoutParams2.width = PoiCollectLargeFontModeUtil.LIZIZ(ditoImageTextData.getWidth());
        }
        DitoIconData icon2 = ditoImageTextData.getIcon();
        if (icon2 != null) {
            imageUrl = icon2.getImageUrl();
        }
        FrescoHelper.LJIIJJI(imageUrl, imageView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoToolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
    }
}
