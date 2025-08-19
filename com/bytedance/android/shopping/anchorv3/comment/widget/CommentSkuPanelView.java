package com.bytedance.android.shopping.anchorv3.comment.widget;

import X.C0XNL;
import Y.ACListenerS51S0100000_14;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.anchorv3.SkuTextViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentSkuPanelView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentSkuPanelView extends FrameLayout {
    public final ScrollView a;
    public final FrameLayout b;
    public CommentViewModel c;
    public Function1<? super String, Unit> d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public Function0<Unit> g;
    public final List<SkuTextViewGroup> h;
    public final Map<String, String> i;
    public final Map<String, String> j;

    public final void LIZIZ() {
        Map<String, String> map;
        LIZ(this.j);
        setTextViewSelected(this.i);
        CommentViewModel commentViewModel = this.c;
        if (commentViewModel != null && (map = commentViewModel.i) != null) {
            ((LinkedHashMap) map).clear();
            map.putAll(this.i);
        }
    }

    public final void setSelectedSkuInfo(Map<String, String> skuRequestParams) {
        Intrinsics.checkNotNullParameter(skuRequestParams, "skuRequestParams");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.i;
        linkedHashMap.clear();
        linkedHashMap.putAll(skuRequestParams);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.j;
        linkedHashMap2.clear();
        linkedHashMap2.putAll(skuRequestParams);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentSkuPanelView", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentSkuPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Map<String, String> skuInfo) {
        Object obj;
        SkuTextViewGroup next;
        Intrinsics.checkNotNullParameter(skuInfo, "skuInfo");
        Iterator<T> it = skuInfo.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Iterator<SkuTextViewGroup> it2 = this.h.iterator();
            while (true) {
                obj = null;
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(next.getSpecKey(), entry.getKey())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SkuTextViewGroup skuTextViewGroup = next;
            if (skuTextViewGroup != null) {
                Iterator<T> it3 = skuTextViewGroup.getTextViewList().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next2 = it3.next();
                    if (Intrinsics.areEqual(((TextView) next2).getText(), entry.getValue())) {
                        obj = next2;
                        break;
                    }
                }
                TextView textView = (TextView) obj;
                if (textView != null) {
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(companion.getColor(context, R.color.TextReverse2));
                    textView.setBackgroundResource(R.drawable.__res_0x7f081932);
                }
            }
        }
    }

    public final void setTextViewSelected(Map<String, String> skuInfo) {
        Object obj;
        SkuTextViewGroup next;
        Intrinsics.checkNotNullParameter(skuInfo, "skuInfo");
        Iterator<T> it = skuInfo.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Iterator<SkuTextViewGroup> it2 = this.h.iterator();
            while (true) {
                obj = null;
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(next.getSpecKey(), entry.getKey())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SkuTextViewGroup skuTextViewGroup = next;
            if (skuTextViewGroup != null) {
                Iterator<T> it3 = skuTextViewGroup.getTextViewList().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next2 = it3.next();
                    if (Intrinsics.areEqual(((TextView) next2).getText(), entry.getValue())) {
                        obj = next2;
                        break;
                    }
                }
                TextView textView = (TextView) obj;
                if (textView != null) {
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(companion.getColor(context, R.color.__res_0x7f06087b));
                    textView.setBackgroundResource(R.drawable.__res_0x7f081934);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentSkuPanelView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new ArrayList();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d0c, this, true);
        this.a = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gv2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gvz);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gv3);
        this.b = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS51S0100000_14(this, 13));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.15P0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C15P0.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C15P0 c15p0, View view) {
                    CommentParams commentParams;
                    String simpleName;
                    String string;
                    Map<String, String> map;
                    Collection collectionValues;
                    Map<String, String> map2;
                    CommentSkuPanelView commentSkuPanelView = c15p0.a;
                    CommentViewModel commentViewModel = commentSkuPanelView.c;
                    if (commentViewModel != null && (map2 = commentViewModel.i) != null) {
                        ((LinkedHashMap) map2).clear();
                        map2.putAll(commentSkuPanelView.j);
                    }
                    CommentSkuPanelView commentSkuPanelView2 = c15p0.a;
                    Function1<? super String, Unit> function1 = commentSkuPanelView2.d;
                    boolean z = false;
                    if (function1 != null) {
                        CommentViewModel commentViewModel2 = commentSkuPanelView2.c;
                        if (commentViewModel2 == null || (map = commentViewModel2.i) == null || (collectionValues = ((LinkedHashMap) map).values()) == null || !(!collectionValues.isEmpty()) || (string = CollectionsKt___CollectionsKt.joinToString$default(collectionValues, " ", null, null, 0, null, null, 62, null)) == null) {
                            string = ResourceHelper.Companion.getString(context, R.string.__res_0x7f111739, new Object[0]);
                        }
                        function1.invoke(string);
                    }
                    Function0<Unit> function0 = c15p0.a.e;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    Function0<Unit> function02 = c15p0.a.f;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    Function0<Unit> function03 = c15p0.a.g;
                    if (function03 != null) {
                        function03.invoke();
                    }
                    c15p0.a.setVisibility(8);
                    EventBusWrapper.post(new C0O6J(false));
                    CommentViewModel commentViewModel3 = c15p0.a.c;
                    if (commentViewModel3 != null) {
                        commentViewModel3.w = false;
                        StatTagItem statTagItem = commentViewModel3.z.LJII;
                        if (statTagItem != null && !statTagItem.isStat()) {
                            z = true;
                        }
                    }
                    if (z) {
                        CommentViewModel commentViewModel4 = c15p0.a.c;
                        if (commentViewModel4 != null) {
                            StatTagItem statTagItem2 = commentViewModel4.z.LJII;
                            if (statTagItem2 == null) {
                                statTagItem2 = new StatTagItem(1L, -1L, "", "", -2L, true, "", 0L);
                            }
                            commentViewModel4.z.LJI(statTagItem2, true);
                        }
                    } else {
                        CommentViewModel commentViewModel5 = c15p0.a.c;
                        if (commentViewModel5 != null) {
                            commentViewModel5.z.LJI(new StatTagItem(1L, -1L, "", "", -2L, true, "", 0L), true);
                        }
                    }
                    C15UM c15um = C15UM.LIZ;
                    CommentViewModel commentViewModel6 = c15p0.a.c;
                    if (commentViewModel6 != null) {
                        commentParams = commentViewModel6.b;
                    } else {
                        commentParams = null;
                    }
                    Context context2 = context;
                    c15um.getClass();
                    C15UM.LJII(context2, commentParams, "comfirm_select_comment");
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c15p0.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentSkuPanelView$2", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentSkuPanelView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LIZJ(String str, String str2, String str3) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object obj = null;
        if (str2 == null) {
            Iterator it = ((ArrayList) this.h).iterator();
            while (true) {
                if (it.hasNext()) {
                    next4 = it.next();
                    if (Intrinsics.areEqual(((SkuTextViewGroup) next4).getSpecKey(), str)) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            SkuTextViewGroup skuTextViewGroup = (SkuTextViewGroup) next4;
            if (skuTextViewGroup != null) {
                Iterator<T> it2 = skuTextViewGroup.getTextViewList().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next5 = it2.next();
                    if (Intrinsics.areEqual(((TextView) next5).getText(), str3)) {
                        obj = next5;
                        break;
                    }
                }
                TextView textView = (TextView) obj;
                if (textView != null) {
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(companion.getColor(context, R.color.__res_0x7f06087b));
                    textView.setBackgroundResource(R.drawable.__res_0x7f081934);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str2, str3)) {
            Iterator it3 = ((ArrayList) this.h).iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (Intrinsics.areEqual(((SkuTextViewGroup) next3).getSpecKey(), str)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            SkuTextViewGroup skuTextViewGroup2 = (SkuTextViewGroup) next3;
            if (skuTextViewGroup2 == null) {
                return;
            }
            Iterator<T> it4 = skuTextViewGroup2.getTextViewList().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next6 = it4.next();
                if (Intrinsics.areEqual(((TextView) next6).getText(), str3)) {
                    obj = next6;
                    break;
                }
            }
            TextView textView2 = (TextView) obj;
            if (textView2 == null) {
                return;
            }
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = textView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(companion2.getColor(context2, R.color.TextReverse2));
            textView2.setBackgroundResource(R.drawable.__res_0x7f081932);
            return;
        }
        Iterator it5 = ((ArrayList) this.h).iterator();
        while (true) {
            if (it5.hasNext()) {
                next = it5.next();
                if (Intrinsics.areEqual(((SkuTextViewGroup) next).getSpecKey(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SkuTextViewGroup skuTextViewGroup3 = (SkuTextViewGroup) next;
        if (skuTextViewGroup3 == null) {
            return;
        }
        Iterator<T> it6 = skuTextViewGroup3.getTextViewList().iterator();
        while (true) {
            if (it6.hasNext()) {
                next2 = it6.next();
                if (Intrinsics.areEqual(((TextView) next2).getText(), str3)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        TextView textView3 = (TextView) next2;
        if (textView3 != null) {
            ResourceHelper.Companion companion3 = ResourceHelper.Companion;
            Context context3 = textView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView3.setTextColor(companion3.getColor(context3, R.color.__res_0x7f06087b));
            textView3.setBackgroundResource(R.drawable.__res_0x7f081934);
        }
        Iterator<T> it7 = skuTextViewGroup3.getTextViewList().iterator();
        while (true) {
            if (!it7.hasNext()) {
                break;
            }
            Object next7 = it7.next();
            if (Intrinsics.areEqual(((TextView) next7).getText(), str2)) {
                obj = next7;
                break;
            }
        }
        TextView textView4 = (TextView) obj;
        if (textView4 == null) {
            return;
        }
        ResourceHelper.Companion companion4 = ResourceHelper.Companion;
        Context context4 = textView4.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView4.setTextColor(companion4.getColor(context4, R.color.TextReverse2));
        textView4.setBackgroundResource(R.drawable.__res_0x7f081932);
    }
}
