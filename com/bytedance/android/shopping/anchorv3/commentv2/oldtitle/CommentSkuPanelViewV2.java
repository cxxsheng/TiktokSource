package com.bytedance.android.shopping.anchorv3.commentv2.oldtitle;

import X.C0XNL;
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
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.oldtitle.CommentSkuPanelViewV2;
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
public final class CommentSkuPanelViewV2 extends FrameLayout {
    public final ScrollView a;
    public final FrameLayout b;
    public CommentViewModelV2 c;
    public Function1<? super String, Unit> d;
    public Function0<Unit> e;
    public final List<SkuTextViewGroup> f;
    public final Map<String, String> g;
    public final Map<String, String> h;

    public final void setSelectedSkuInfo(Map<String, String> skuRequestParams) {
        Intrinsics.checkNotNullParameter(skuRequestParams, "skuRequestParams");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.g;
        linkedHashMap.clear();
        linkedHashMap.putAll(skuRequestParams);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.h;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.oldtitle.CommentSkuPanelViewV2", "com_bytedance_android_shopping_anchorv3_commentv2_oldtitle_CommentSkuPanelViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextViewSelected(Map<String, String> skuInfo) {
        Object obj;
        SkuTextViewGroup next;
        Intrinsics.checkNotNullParameter(skuInfo, "skuInfo");
        Iterator<T> it = skuInfo.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Iterator<SkuTextViewGroup> it2 = this.f.iterator();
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
    public CommentSkuPanelViewV2(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new ArrayList();
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d0d, this, true);
        this.a = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gv2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gvz);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gv3);
        this.b = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.15Oz
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC20556215Oz.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC20556215Oz viewOnClickListenerC20556215Oz, View view) {
                    String simpleName;
                    Map<String, String> map;
                    Object next;
                    Function0<Unit> function0 = viewOnClickListenerC20556215Oz.a.e;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    viewOnClickListenerC20556215Oz.a.setVisibility(8);
                    EventBusWrapper.post(new C0O6J(false));
                    CommentSkuPanelViewV2 commentSkuPanelViewV2 = viewOnClickListenerC20556215Oz.a;
                    Map<String, String> skuInfo = commentSkuPanelViewV2.h;
                    Intrinsics.checkNotNullParameter(skuInfo, "skuInfo");
                    Iterator it = ((LinkedHashMap) skuInfo).entrySet().iterator();
                    while (true) {
                        simpleName = null;
                        Object obj = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        Iterator it2 = ((ArrayList) commentSkuPanelViewV2.f).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (Intrinsics.areEqual(((SkuTextViewGroup) next).getSpecKey(), entry.getKey())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        SkuTextViewGroup skuTextViewGroup = (SkuTextViewGroup) next;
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
                                Context context2 = textView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                textView.setTextColor(companion.getColor(context2, R.color.TextReverse2));
                                textView.setBackgroundResource(R.drawable.__res_0x7f081932);
                            }
                        }
                    }
                    commentSkuPanelViewV2.setTextViewSelected(commentSkuPanelViewV2.g);
                    CommentViewModelV2 commentViewModelV2 = commentSkuPanelViewV2.c;
                    if (commentViewModelV2 != null && (map = commentViewModelV2.q) != null) {
                        ((LinkedHashMap) map).clear();
                        map.putAll(commentSkuPanelViewV2.g);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC20556215Oz.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.oldtitle.CommentSkuPanelViewV2$1", "com_bytedance_android_shopping_anchorv3_commentv2_oldtitle_CommentSkuPanelViewV2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.15P1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C15P1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C15P1 c15p1, View view) {
                    CommentParams commentParams;
                    String string;
                    Map<String, String> map;
                    Collection collectionValues;
                    Map<String, String> map2;
                    CommentSkuPanelViewV2 commentSkuPanelViewV2 = c15p1.a;
                    CommentViewModelV2 commentViewModelV2 = commentSkuPanelViewV2.c;
                    if (commentViewModelV2 != null && (map2 = commentViewModelV2.q) != null) {
                        ((LinkedHashMap) map2).clear();
                        map2.putAll(commentSkuPanelViewV2.h);
                    }
                    CommentSkuPanelViewV2 commentSkuPanelViewV22 = c15p1.a;
                    Function1<? super String, Unit> function1 = commentSkuPanelViewV22.d;
                    String simpleName = null;
                    if (function1 != null) {
                        CommentViewModelV2 commentViewModelV22 = commentSkuPanelViewV22.c;
                        if (commentViewModelV22 == null || (map = commentViewModelV22.q) == null || (collectionValues = ((LinkedHashMap) map).values()) == null || !(!collectionValues.isEmpty()) || (string = CollectionsKt___CollectionsKt.joinToString$default(collectionValues, " ", null, null, 0, null, null, 62, null)) == null) {
                            string = ResourceHelper.Companion.getString(context, R.string.__res_0x7f111739, new Object[0]);
                        }
                        function1.invoke(string);
                    }
                    Function0<Unit> function0 = c15p1.a.e;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    c15p1.a.setVisibility(8);
                    EventBusWrapper.post(new C0O6J(false));
                    CommentViewModelV2 commentViewModelV23 = c15p1.a.c;
                    if (commentViewModelV23 != null) {
                        commentViewModelV23.n = false;
                        commentViewModelV23.LJJIIZI(new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L), new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L), true, CommentRefreshFrom.SKU_CHANGED, null);
                    }
                    C15UM c15um = C15UM.LIZ;
                    CommentViewModelV2 commentViewModelV24 = c15p1.a.c;
                    if (commentViewModelV24 != null) {
                        commentParams = commentViewModelV24.u;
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
                            sb.append(c15p1.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.oldtitle.CommentSkuPanelViewV2$2", "com_bytedance_android_shopping_anchorv3_commentv2_oldtitle_CommentSkuPanelViewV2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LIZ(String str, String str2, String str3) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object obj = null;
        if (str2 == null) {
            Iterator it = ((ArrayList) this.f).iterator();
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
            Iterator it3 = ((ArrayList) this.f).iterator();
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
        Iterator it5 = ((ArrayList) this.f).iterator();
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
