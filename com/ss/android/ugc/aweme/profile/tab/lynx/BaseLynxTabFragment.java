package com.ss.android.ugc.aweme.profile.tab.lynx;

import X.AbstractC19287710Rc;
import X.AbstractC21633419ej;
import X.C0G0D;
import X.C10MI;
import X.C10MJ;
import X.C10MK;
import X.C10N9;
import X.C10NA;
import X.C10P5;
import X.C10QX;
import X.C10RI;
import X.C10TZ;
import X.C14HE;
import X.C1865690yXc;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19348710g6;
import X.C920003bv;
import X.InterfaceC19288210Rh;
import X.InterfaceC373400Edj;
import X.InterpolatorC1383470lzq;
import Y.ACListenerS25S0200000_12;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop;
import com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public abstract class BaseLynxTabFragment extends AbstractC19287710Rc implements IProfileTabVisibleListener {
    public DuxImageView A;
    public String H;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f11848m;
    public boolean n;
    public String o;
    public User p;
    public ProfileTabItem q;
    public InterfaceC19288210Rh r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public C10P5 f11849t;
    public boolean u;
    public String v;
    public String w;
    public View y;
    public DuxTextView z;
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 628));
    public final C10MI B = new JsEventSubscriber() { // from class: X.10MI
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            boolean z;
            String string2;
            String string3;
            String string4;
            boolean z2;
            String string5;
            String str;
            String uid;
            String url;
            User user;
            DuxImageView duxImageView;
            DuxTextView duxTextView;
            View view;
            ConstraintLayout constraintLayout;
            Drawable background;
            String string6;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            String str2 = "";
            if (params == null || (string = params.getString("reactId")) == null) {
                string = "";
            }
            if (Intrinsics.areEqual(jsEvent.getEventName(), "profile_lynx_tab_btn_show") && Intrinsics.areEqual(this.a.getSessionId(), string)) {
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    z = params2.getBoolean("is_show");
                } else {
                    z = false;
                }
                XReadableMap params3 = jsEvent.getParams();
                if (params3 == null || (string2 = params3.getString("text")) == null) {
                    string2 = "";
                }
                XReadableMap params4 = jsEvent.getParams();
                if (params4 == null || (string3 = params4.getString("icon")) == null) {
                    string3 = "";
                }
                BaseLynxTabFragment baseLynxTabFragment = this.a;
                XReadableMap params5 = jsEvent.getParams();
                if (params5 == null || (string4 = params5.getString("extra_info")) == null) {
                    string4 = "";
                }
                baseLynxTabFragment.H = string4;
                XReadableMap params6 = jsEvent.getParams();
                if (params6 != null) {
                    z2 = params6.getBoolean("need_anim");
                } else {
                    z2 = false;
                }
                XReadableMap params7 = jsEvent.getParams();
                if (params7 == null || (string5 = params7.getString("bg_color")) == null) {
                    string5 = "";
                }
                XReadableMap params8 = jsEvent.getParams();
                if (params8 != null && (string6 = params8.getString("text_color")) != null) {
                    str2 = string6;
                }
                String queryParameter = null;
                try {
                    if (StringsKt__StringsJVMKt.startsWith$default(string5, "#", false, 2, null) && (view = this.a.y) != null && (constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container)) != null && (background = constraintLayout.getBackground()) != null) {
                        background.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string5));
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(str2, "#", false, 2, null) && (duxTextView = this.a.z) != null) {
                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ly.bas152", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("profile_lynx_tab_btn_show color illegal: bg_color: ");
                    sb.append(string5);
                    sb.append(", text_color: ");
                    sb.append(str2);
                    sb.append(", msg: ");
                    sb.append(e.getMessage());
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                }
                if (z) {
                    DuxTextView duxTextView2 = this.a.z;
                    if (duxTextView2 != null) {
                        duxTextView2.setText(string2);
                    }
                    if (!TextUtils.isEmpty(string3) && (duxImageView = this.a.A) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(string3);
                        DisplayMetrics displayMetrics = C09IS.LIZ;
                        lightenImageRequestBuilderLoad.LIZLLL(C09IT.LIZIZ(duxImageView));
                        lightenImageRequestBuilderLoad.intoImageView(duxImageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                    if (z2) {
                        this.a.KV(true);
                    } else {
                        View view2 = this.a.y;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                    }
                    BaseLynxTabFragment baseLynxTabFragment2 = this.a;
                    ProfileTabItem profileTabItem = baseLynxTabFragment2.q;
                    if (profileTabItem != null && profileTabItem.getId() == 31) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (baseLynxTabFragment2.g) {
                            str = "personal_homepage";
                        } else {
                            str = "others_homepage";
                        }
                        eventMapBuilderNewBuilder.appendParam("page_name", str);
                        C10P5 c10p5 = baseLynxTabFragment2.f11849t;
                        if (c10p5 != null && (user = c10p5.LIZIZ) != null) {
                            uid = user.getUid();
                        } else {
                            uid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", uid);
                        ProfileTabItem profileTabItem2 = baseLynxTabFragment2.q;
                        if (profileTabItem2 != null && (url = profileTabItem2.getUrl()) != null) {
                            queryParameter = Uri.parse(url).getQueryParameter("cid");
                        }
                        eventMapBuilderNewBuilder.appendParam("ysz_cid", queryParameter);
                        eventMapBuilderNewBuilder.appendParam("maidian_type", 1);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_short_comment_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment", "com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment", "lynxTabButtonShowMobEvent", "()V", "0");
                        return;
                    }
                    return;
                }
                if (z2) {
                    this.a.KV(false);
                    return;
                }
                View view3 = this.a.y;
                if (view3 == null) {
                    return;
                }
                view3.setVisibility(8);
            }
        }
    };
    public final C10MK C = new JsEventSubscriber() { // from class: X.10MK
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            XReadableMap params;
            Map<String, Object> map;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params2 = jsEvent.getParams();
            if (params2 == null || (string = params2.getString("reactId")) == null) {
                string = "";
            }
            if (Intrinsics.areEqual(jsEvent.getEventName(), "fe_feature_for_client_ai") && Intrinsics.areEqual(this.a.getSessionId(), string) && (params = jsEvent.getParams()) != null && (map = params.toMap()) != null) {
                map.toString();
            }
        }
    };
    public final C10QX D = new JsEventSubscriber() { // from class: X.10QX
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params == null || (string = params.getString("reactId")) == null) {
                string = "";
            }
            if (Intrinsics.areEqual(jsEvent.getEventName(), "profile_lynx_tab_scroll_to_top") && Intrinsics.areEqual(this.a.getSessionId(), string)) {
                EventBusWrapper.post(new C10QY(this.a.g));
            }
        }
    };
    public final C10MJ E = new JsEventSubscriber() { // from class: X.10MJ
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            XReadableMap params;
            int i;
            ProfileTabItem profileTabItem;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params2 = jsEvent.getParams();
            if (params2 == null || (string = params2.getString("reactId")) == null) {
                string = "";
            }
            if (Intrinsics.areEqual(jsEvent.getEventName(), "profile_lynx_tab_count_update") && Intrinsics.areEqual(this.a.getSessionId(), string) && (params = jsEvent.getParams()) != null && (i = params.getInt("count")) >= 0 && (profileTabItem = this.a.q) != null) {
                EventBusWrapper.post(new C0URL(profileTabItem.getId(), i));
            }
        }
    };
    public final C10N9 F = new JsEventSubscriber() { // from class: X.10N9
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            C19291410Sn c19291410SnLIZLLL;
            C10TZ c10tz;
            MoleQuickTop moleQuickTopLJIIIZ;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params == null || (string = params.getString("reactId")) == null) {
                string = "";
            }
            if (Intrinsics.areEqual(jsEvent.getEventName(), "profile_lynx_tab_show_quick_top") && Intrinsics.areEqual(this.a.getSessionId(), string)) {
                ArrayList<Integer> arrayList = C3232017b.LIZ;
                if (C3232017b.LIZ(this.a.f) && (c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.a)) != null && (c10tz = c19291410SnLIZLLL.a) != null && (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) != null) {
                    moleQuickTopLJIIIZ.LJJI(this.a, false);
                }
            }
        }
    };
    public final C10NA G = new JsEventSubscriber() { // from class: X.10NA
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            C19291410Sn c19291410SnLIZLLL;
            C10TZ c10tz;
            MoleQuickTop moleQuickTopLJIIIZ;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params == null || (string = params.getString("reactId")) == null) {
                string = "";
            }
            if (Intrinsics.areEqual(jsEvent.getEventName(), "profile_lynx_tab_hide_quick_top") && Intrinsics.areEqual(this.a.getSessionId(), string)) {
                ArrayList<Integer> arrayList = C3232017b.LIZ;
                if (C3232017b.LIZ(this.a.f) && (c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.a)) != null && (c10tz = c19291410SnLIZLLL.a) != null && (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) != null) {
                    moleQuickTopLJIIIZ.LJIJJ(this.a, false);
                }
            }
        }
    };

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return false;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    public abstract void PV(String str, JSONObject jSONObject);

    public abstract void RV();

    public abstract int getLayoutId();

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab/lynx/BaseLynxTabFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseLynxTabFragment";
    }

    public abstract String getSessionId();

    public abstract void initView(View view);

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        return false;
    }

    public abstract void load();

    public abstract void registerJsEvent();

    public abstract void release();

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        super.clearData();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (this.l == null) {
            return;
        }
        RV();
        release();
    }

    public final String getEnterFrom() {
        C10TZ c10tz;
        C19290610Sf c19290610SfLJIILIIL;
        if (this.g) {
            MyPandaFragment myPandaFragmentLIZ = C19287610Rb.LIZ(this);
            if (myPandaFragmentLIZ != null && (c10tz = myPandaFragmentLIZ.f) != null && (c19290610SfLJIILIIL = c10tz.LJIILIIL()) != null) {
                return c19290610SfLJIILIIL.LJIIIZ;
            }
            return null;
        }
        C19348710g6 c19348710g6LIZJ = C19288310Ri.LIZJ(this);
        if (c19348710g6LIZJ != null) {
            return c19348710g6LIZJ.LJFF;
        }
        return null;
    }

    public final String getEnterMethod() {
        C10TZ c10tz;
        C19290610Sf c19290610SfLJIILIIL;
        if (this.g) {
            MyPandaFragment myPandaFragmentLIZ = C19287610Rb.LIZ(this);
            if (myPandaFragmentLIZ != null && (c10tz = myPandaFragmentLIZ.f) != null && (c19290610SfLJIILIIL = c10tz.LJIILIIL()) != null) {
                return c19290610SfLJIILIIL.LJIIJ;
            }
            return null;
        }
        C19348710g6 c19348710g6LIZJ = C19288310Ri.LIZJ(this);
        if (c19348710g6LIZJ != null) {
            return c19348710g6LIZJ.LJIL;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> JV() {
        /*
            r6 = this;
            boolean r0 = r6.s
            if (r0 == 0) goto L52
            X.10Sf r1 = X.C19287610Rb.LIZJ(r6)
        L8:
            r0 = 1
            kotlin.Pair[] r5 = new kotlin.Pair[r0]
            r4 = 0
            if (r1 == 0) goto L41
            com.ss.android.ugc.aweme.profile.model.User r0 = r1.LJIIIIZZ
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r0.getProfileTabInfoStruct()
            if (r0 == 0) goto L41
            java.util.List r0 = r0.getProfileTabList()
            if (r0 == 0) goto L41
            java.util.Iterator r3 = r0.iterator()
        L22:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L50
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r0
            int r1 = r0.getId()
            r0 = 29
            if (r1 != r0) goto L22
        L37:
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r2 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r2
            if (r2 == 0) goto L41
            java.lang.String r1 = r2.getTabMobParams()
            if (r1 != 0) goto L43
        L41:
            java.lang.String r1 = ""
        L43:
            java.lang.String r0 = "server_mob_params"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r5[r4] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r5)
            return r0
        L50:
            r2 = 0
            goto L37
        L52:
            X.10Sf r1 = X.C19288310Ri.LIZ(r6)
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment.JV():java.util.Map");
    }

    public final Uri NV() {
        String url;
        ProfileTabItem profileTabItem = this.q;
        if (profileTabItem != null && (url = profileTabItem.getUrl()) != null && !TextUtils.isEmpty(url)) {
            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
            for (Map.Entry entry : ((HashMap) HV()).entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            return builderBuildUpon.build();
        }
        return null;
    }

    public final LynxInitDataWrapper MV() throws JSONException {
        C19290610Sf c19290610SfLIZ;
        String uid;
        String secUid;
        JSONObject jSONObject = new JSONObject();
        if (this.s) {
            c19290610SfLIZ = C19287610Rb.LIZJ(this);
        } else {
            c19290610SfLIZ = C19288310Ri.LIZ(this);
        }
        if (c19290610SfLIZ != null) {
            String str = c19290610SfLIZ.LJIIIZ;
            ProfileTabItem profileTabItem = this.q;
            if (profileTabItem != null && profileTabItem.getId() == 30) {
                str = this.g ? "personal_homepage" : "others_homepage";
            }
            jSONObject.put("enter_from", str);
            User user = c19290610SfLIZ.LJIIIIZZ;
            String str2 = "";
            if (user == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            jSONObject.put("user_id", uid);
            User user2 = c19290610SfLIZ.LJIIIIZZ;
            if (user2 != null && (secUid = user2.getSecUid()) != null) {
                str2 = secUid;
            }
            jSONObject.put("sec_user_id", str2);
            if (StringUtilKt.isNotNullOrEmpty(c19290610SfLIZ.LJIIJ)) {
                jSONObject.put("enter_method", c19290610SfLIZ.LJIIJ);
            }
            if (StringUtilKt.isNotNullOrEmpty(c19290610SfLIZ.LJIIJJI)) {
                jSONObject.put("previous_page", c19290610SfLIZ.LJIIJJI);
            }
            if (StringUtilKt.isNotNullOrEmpty(c19290610SfLIZ.LJIILIIL)) {
                jSONObject.put("enter_aweme_id", c19290610SfLIZ.LJIIJJI);
            }
            if (StringUtilKt.isNotNullOrEmpty(c19290610SfLIZ.LJIILJJIL)) {
                jSONObject.put("enter_aweme_type", c19290610SfLIZ.LJIILJJIL);
            }
            User user3 = c19290610SfLIZ.LJIIIIZZ;
            if (user3 != null) {
                jSONObject.put("follow_status", user3.getFollowerStatus());
            }
            for (Map.Entry<String, String> entry : c19290610SfLIZ.LJ().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("__clientData", jSONObject);
        LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return companion.fromString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x036f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> HV() {
        /*
            Method dump skipped, instructions count: 1064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment.HV():java.util.Map");
    }

    @Override // X.AbstractC19287710Rc
    public final boolean AV(int i) {
        PV("clickQuickTop", new JSONObject());
        return false;
    }

    public final void IV(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, MV());
        contextProviderFactory.registerHolder(InterfaceC373400Edj.class, new InterfaceC373400Edj() { // from class: X.10Re
            @Override // X.InterfaceC373400Edj
            public final Map<String, Object> OD() {
                return this.a.JV();
            }
        });
    }

    public final void KV(boolean z) {
        if (z) {
            final View view = this.y;
            if (view != null) {
                view.animate().cancel();
                view.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(150L).setInterpolator(new InterpolatorC1383470lzq() { // from class: X.0lzz
                    {
                        PointF pointF = this.LIZIZ;
                        pointF.x = 0.15f;
                        pointF.x = 0.12f;
                        pointF.x = 0.0f;
                        pointF.x = 1.0f;
                    }
                }).setListener(new AnimatorListenerAdapter() { // from class: X.03ig
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        View view2 = view;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        view.setScaleX(0.8f);
                        view.setScaleY(0.8f);
                        view.setAlpha(0.0f);
                        View view2 = view;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                    }
                }).start();
                return;
            }
            return;
        }
        final View view2 = this.y;
        if (view2 == null) {
            return;
        }
        view2.animate().cancel();
        view2.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).setDuration(150L).setInterpolator(new InterpolatorC1383470lzq() { // from class: X.0lzz
            {
                PointF pointF = this.LIZIZ;
                pointF.x = 0.15f;
                pointF.x = 0.12f;
                pointF.x = 0.0f;
                pointF.x = 1.0f;
            }
        }).setListener(new AnimatorListenerAdapter() { // from class: X.03ih
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                View view3 = view2;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                view2.setAlpha(1.0f);
                View view3 = view2;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            }
        }).start();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) throws JSONException {
        String str;
        String uid;
        String str2;
        String groupIdForMob;
        String str3;
        String uid2;
        String str4;
        String creativeIdStr;
        String logExtra;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ2;
        User user;
        Aweme aweme3;
        User user2;
        String str5;
        String str6;
        super.setUserVisibleHint(z);
        if (this.l == null) {
            return;
        }
        Aweme aweme4 = null;
        if (!this.g) {
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this);
            if (c19290610SfLIZ != null) {
                str6 = c19290610SfLIZ.LJIILIIL;
            } else {
                str6 = null;
            }
            if (z && this.n && !Intrinsics.areEqual(str6, this.o)) {
                PV("updateQueryParams", FormatExtensionKtKt.toJSONObject(HV()));
                this.o = str6;
            }
        }
        if (z && !this.n && this.l != null) {
            this.n = true;
            load();
            if (!this.g) {
                C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(this);
                if (c19290610SfLIZ2 != null) {
                    str5 = c19290610SfLIZ2.LJIILIIL;
                } else {
                    str5 = null;
                }
                this.o = str5;
            }
        }
        if (z) {
            if (!this.u) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tab_enter_method", this.v);
                PV("profileViewAppeared", jSONObject);
            }
            ProfileTabItem profileTabItem = this.q;
            if (profileTabItem != null && profileTabItem.getId() == 21 && !this.u) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                C10P5 c10p5 = this.f11849t;
                if (c10p5 != null) {
                    str = c10p5.LJIIL;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                C10P5 c10p52 = this.f11849t;
                if (c10p52 != null && (user2 = c10p52.LIZIZ) != null) {
                    uid = user2.getUid();
                } else {
                    uid = null;
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                C10P5 c10p53 = this.f11849t;
                if (c10p53 != null) {
                    str2 = c10p53.LJIILJJIL;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", str2);
                C10P5 c10p54 = this.f11849t;
                if (c10p54 != null && (aweme3 = c10p54.LIZJ) != null) {
                    groupIdForMob = aweme3.getGroupIdForMob();
                } else {
                    groupIdForMob = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
                C10P5 c10p55 = this.f11849t;
                if (c10p55 != null) {
                    str3 = c10p55.LJIILIIL;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("personal_enter_page", str3);
                eventMapBuilderNewBuilder.appendParam("tab_enter_method", this.v);
                C10P5 c10p56 = this.f11849t;
                if (c10p56 != null && (user = c10p56.LIZIZ) != null) {
                    uid2 = user.getUid();
                } else {
                    uid2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("merchant_user_id", uid2);
                C10P5 c10p57 = this.f11849t;
                if (c10p57 != null) {
                    str4 = c10p57.LJIILJJIL;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("personal_enter_method", str4);
                C10P5 c10p58 = this.f11849t;
                if (c10p58 != null && (aweme2 = c10p58.LIZJ) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                    creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr();
                } else {
                    creativeIdStr = null;
                }
                eventMapBuilderNewBuilder.appendParam("cid", creativeIdStr);
                C10P5 c10p59 = this.f11849t;
                if (c10p59 != null && (aweme = c10p59.LIZJ) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    logExtra = awemeRawAdLIZIZ.getLogExtra();
                } else {
                    logExtra = null;
                }
                eventMapBuilderNewBuilder.appendParam("log_extra", logExtra);
                C10P5 c10p510 = this.f11849t;
                if (c10p510 != null) {
                    aweme4 = c10p510.LIZJ;
                }
                eventMapBuilderNewBuilder.appendParam("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme4));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_business_user_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment", "com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment", "setUserVisibleHint", "(Z)V", "0");
            }
        } else if (this.u) {
            PV("profileViewDisappeared", new JSONObject());
        }
        this.u = z;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener
    public final void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        if (this.l == null) {
            return;
        }
        if (z) {
            AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) this.x.getValue();
            if (abstractC21633419ej != null && abstractC21633419ej.isCurrentPager("page_setting")) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("tab_enter_method", this.v);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.ly.bas38", "ovischa", "java/lang/Throwable", ProfileManager.VERSION);
                C10RI.LIZIZ(th);
            }
            PV("profileViewAppearedV2", jSONObject);
            return;
        }
        PV("profileViewDisappearedV2", new JSONObject());
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void OV(java.lang.String r13, boolean r14) {
        /*
            r12 = this;
            java.lang.String r0 = "containerType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            boolean r0 = r12.g
            if (r0 == 0) goto Lb6
            X.10Sf r0 = X.C19287610Rb.LIZJ(r12)
            if (r0 == 0) goto Lc0
            java.lang.String r4 = r0.LJIIJJI
        L11:
            if (r14 == 0) goto Lb2
            java.lang.String r5 = "profile_lynx_tab_load_monitor"
        L15:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            boolean r1 = r12.g
            java.lang.String r0 = "is_self"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "container_type"
            r2.appendParam(r0, r13)
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = r12.q
            if (r0 == 0) goto Laf
            int r1 = r0.getId()
        L2d:
            java.lang.String r0 = "tab_id"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = r12.q
            java.lang.String r3 = ""
            if (r0 == 0) goto L3e
            java.lang.String r1 = r0.getTabComponentType()
            if (r1 != 0) goto L3f
        L3e:
            r1 = r3
        L3f:
            java.lang.String r0 = "bussniss_type"
            r2.appendParam(r0, r1)
            if (r4 == 0) goto L4c
            int r0 = r4.length()
            if (r0 != 0) goto L50
        L4c:
            java.lang.String r4 = r12.getEnterFrom()
        L50:
            java.lang.String r0 = "page_enter_from"
            r2.appendParam(r0, r4)
            java.lang.String r1 = r12.getEnterMethod()
            if (r1 != 0) goto L5c
            r1 = r3
        L5c:
            java.lang.String r0 = "page_enter_method"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = r12.q
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.getUrl()
            if (r0 == 0) goto L6c
            r3 = r0
        L6c:
            java.lang.String r0 = "url"
            r2.appendParam(r0, r3)
            boolean r0 = r12.g
            if (r0 == 0) goto L84
            java.lang.Boolean r1 = X.C19287610Rb.LIZLLL(r12)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r0 = "is_from_home"
            r2.appendParam(r0, r1)
        L84:
            if (r14 != 0) goto L9d
            android.content.Context r0 = r12.getContext()
            if (r0 != 0) goto L92
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
        L92:
            boolean r0 = com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(r0)
            r1 = r0 ^ 1
            java.lang.String r0 = "is_no_network"
            r2.appendParam(r0, r1)
        L9d:
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment"
            java.lang.String r8 = "com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment"
            java.lang.String r9 = "mobLynxTabLoad"
            java.lang.String r10 = "(ZLjava/lang/String;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        Laf:
            r1 = -1
            goto L2d
        Lb2:
            java.lang.String r5 = "profile_lynx_tab_error_monitor"
            goto L15
        Lb6:
            X.10Sf r0 = X.C19288310Ri.LIZ(r12)
            if (r0 == 0) goto Lc0
            java.lang.String r4 = r0.LJIIJJI
            goto L11
        Lc0:
            r4 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment.OV(java.lang.String, boolean):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxTextView duxTextView;
        DuxImageView duxImageView;
        int iLIZ;
        View view;
        Boolean boolValueOf;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.l == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            ProfileTabItem profileTabItem = this.q;
            if (profileTabItem != null && profileTabItem.getId() == 30) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf2 = null;
            if (!z) {
                InterfaceC19288210Rh interfaceC19288210Rh = this.r;
                if (interfaceC19288210Rh != null) {
                    boolValueOf = Boolean.valueOf(interfaceC19288210Rh.LIZIZ());
                } else {
                    boolValueOf = null;
                }
                if (C0G0D.LIZLLL(boolValueOf)) {
                    View view2 = this.f11848m;
                    if (view2 != null) {
                        layoutParams = view2.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        int i = C14HE.LJIIL;
                        C14HE c14he = C920003bv.LIZ;
                        FragmentActivity activity = getActivity();
                        c14he.getClass();
                        marginLayoutParams.bottomMargin = C14HE.LJ(activity);
                    }
                }
            }
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null && (view = parentFragment.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uza);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.tv_title);
            } else {
                duxTextView = null;
            }
            this.z = duxTextView;
            View view3 = this.y;
            if (view3 != null) {
                duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.kgt);
            } else {
                duxImageView = null;
            }
            this.A = duxImageView;
            AhaUtil.Companion.getClass();
            View view4 = this.y;
            InterfaceC19288210Rh interfaceC19288210Rh2 = this.r;
            if (interfaceC19288210Rh2 != null) {
                boolValueOf2 = Boolean.valueOf(interfaceC19288210Rh2.LIZIZ());
            }
            if (C0G0D.LIZLLL(boolValueOf2)) {
                int iLIZ2 = C1865690yXc.LIZ(16.0f);
                int i2 = C14HE.LJIIL;
                C14HE c14he2 = C920003bv.LIZ;
                FragmentActivity activity2 = getActivity();
                c14he2.getClass();
                iLIZ = iLIZ2 + C14HE.LJ(activity2);
            } else {
                iLIZ = C1865690yXc.LIZ(25.0f);
            }
            UIUtils.updateLayoutMargin(view4, 0, 0, 0, iLIZ);
            View view5 = this.y;
            if (view5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS25S0200000_12(view5, this, 26));
            }
            View view6 = this.y;
            if (view6 != null) {
                view6.setVisibility(8);
            }
            this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        registerJsEvent();
        return this.l;
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) throws JSONException {
        C19348710g6 c19348710g6;
        String str;
        JSONObject jSONObject;
        JSONObject jsonObject;
        JSONObject jSONObject2;
        String strOptString;
        String strOptString2;
        String strOptString3;
        ProfileTabInfoStruct profileTabInfoStruct;
        List<ProfileTabItem> profileTabList;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.n = false;
        Object obj = null;
        this.o = null;
        this.f11849t = data;
        this.s = data.LIZ;
        User user = data.LIZIZ;
        this.p = user;
        this.r = data.LJIJI;
        if (user != null && (profileTabInfoStruct = user.getProfileTabInfoStruct()) != null && (profileTabList = profileTabInfoStruct.getProfileTabList()) != null) {
            for (ProfileTabItem profileTabItem : profileTabList) {
                if (profileTabItem.getId() == i) {
                    break;
                }
            }
            profileTabItem = null;
        } else {
            profileTabItem = null;
        }
        this.q = profileTabItem;
        this.w = data.LJFF;
        Bundle bundle = data.LJI;
        if (bundle != null) {
            String string = bundle.getString("ecom_share_track_params");
            if (string != null) {
                jsonObject = JsonUtilKt.toJsonObject(string);
            } else {
                jsonObject = null;
            }
            if (StringUtilKt.isNotNullOrEmpty(this.w)) {
                jSONObject2 = new JSONObject(this.w);
            } else {
                jSONObject2 = new JSONObject();
            }
            if (jsonObject == null) {
                strOptString = null;
            } else {
                try {
                    strOptString = jsonObject.optString("is_ec_shopping");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ly.bas38", "infrd", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            jSONObject2.put("is_ec_shopping", strOptString);
            if (jsonObject == null) {
                strOptString2 = null;
            } else {
                strOptString2 = jsonObject.optString("share_object");
            }
            jSONObject2.put("share_object", strOptString2);
            if (jsonObject == null) {
                strOptString3 = null;
            } else {
                strOptString3 = jsonObject.optString("share_content");
            }
            jSONObject2.put("share_content", strOptString3);
            this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        }
        C10P5 c10p5 = this.f11849t;
        if (c10p5 != null) {
            obj = c10p5.LJIIZILJ;
        }
        if ((obj instanceof C19348710g6) && (c19348710g6 = (C19348710g6) obj) != null && (str = c19348710g6.LJIILJJIL) != null) {
            if (StringUtilKt.isNotNullOrEmpty(this.w)) {
                jSONObject = new JSONObject(this.w);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("life_trace_session_id", str);
            this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void LLFF(int i, int i2, int i3, int i4) throws JSONException {
        int screenHeight = (UIUtils.getScreenHeight(getContext()) - (i3 - i)) - i4;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("scroll_bottom", UIUtils.px2dip(getContext(), screenHeight));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ly.bas38", "oproscr1", "org/json/JSONException", ProfileManager.VERSION);
        }
        PV("profileScrollBottom", jSONObject);
    }
}
