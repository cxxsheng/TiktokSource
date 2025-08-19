package com.ss.android.ugc.aweme.poi.anchor.poi.publish.lynx;

import X.C028L;
import X.C041T;
import X.C1062603yv;
import X.C1183904dO;
import X.C1509005oj;
import X.C1526220pi5;
import X.C16KD;
import X.C16KF;
import X.C16KI;
import X.C16KM;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PublishPageItem;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class SelectPoiFragment extends Fragment implements ViewPager.OnPageChangeListener, SceneInterface {
    public static final C1509005oj Companion = new Object() { // from class: X.05oj
    };
    public boolean fromJsb;
    public BulletCardView mFloatBallView;
    public HashMap<String, Object> mGlobalProps;
    public BulletCardView mHeadView;
    public C16KF mPagerAdapter;
    public C1062603yv mViewPager;
    public final List<PublishPageItem> mPages = new ArrayList();
    public final C16KI subscriber = new JsEventSubscriber() { // from class: X.16KI
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params != null && params.getBoolean("from_jsb") && !this.a.fromJsb) {
                return;
            }
            String eventName = jsEvent.getEventName();
            int iHashCode = eventName.hashCode();
            if (iHashCode != 112593050) {
                if (iHashCode != 234341316) {
                    if (iHashCode == 511895875 && eventName.equals("lynx_publish_back_press")) {
                        this.a.onBackPress();
                        return;
                    }
                    return;
                }
                if (!eventName.equals("poi_open_tool_box")) {
                    return;
                }
                this.a.showPopWidget(jsEvent);
                return;
            }
            if (!eventName.equals("lynx_publish_select_page")) {
                return;
            }
            this.a.onSelectPage(jsEvent);
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/anchor/poi/publish/lynx/SelectPoiFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SelectPoiFragment";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    public final void tryHideDebugTag() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        C16KD c16kd;
        super.onPause();
        BulletCardView bulletCardView = this.mHeadView;
        if (bulletCardView != null) {
            bulletCardView.onEnterBackground();
        }
        C16KF c16kf = this.mPagerAdapter;
        if (c16kf != null && (c16kd = c16kf.c.get(c16kf.d)) != null) {
            c16kd.onEnterBackground();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        C16KD c16kd;
        super.onResume();
        BulletCardView bulletCardView = this.mHeadView;
        if (bulletCardView != null) {
            bulletCardView.onEnterForeground();
        }
        C16KF c16kf = this.mPagerAdapter;
        if (c16kf != null && (c16kd = c16kf.c.get(c16kf.d)) != null) {
            c16kd.onEnterForeground();
        }
    }

    public final boolean onBackPress() {
        C16KF c16kf = this.mPagerAdapter;
        if (c16kf == null) {
            return false;
        }
        Intrinsics.checkNotNull(c16kf);
        final C16KD c16kd = c16kf.c.get(c16kf.d);
        if (c16kd == null || !c16kd.e) {
            return false;
        }
        c16kd.onEvent(new IEvent(c16kd) { // from class: X.16KH
            public final JSONObject LIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "lynx_publish_page_event";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZ;
            }

            {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "onBackPress");
                jSONObject.put("curTag", c16kd.getPageTag());
                this.LIZ = jSONObject;
            }
        });
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C16KF c16kf = this.mPagerAdapter;
        if (c16kf != null) {
            int size = c16kf.a.size();
            for (int i = 0; i < size; i++) {
                C16KD c16kd = c16kf.c.get(i);
                if (c16kd != null) {
                    c16kd.release();
                }
            }
            c16kf.c.clear();
        }
        C1062603yv c1062603yv = this.mViewPager;
        if (c1062603yv != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1062603yv);
        }
        BulletCardView bulletCardView = this.mHeadView;
        if (bulletCardView != null) {
            bulletCardView.release();
        }
        HashMap<String, Object> map = this.mGlobalProps;
        if (map != null) {
            map.clear();
        }
        EventCenter.unregisterJsEventSubscriber("lynx_publish_select_page", this.subscriber);
        EventCenter.unregisterJsEventSubscriber("lynx_publish_back_press", this.subscriber);
        EventCenter.unregisterJsEventSubscriber("poi_open_tool_box", this.subscriber);
    }

    private final void selectPage(int i) throws Resources.NotFoundException {
        C1062603yv c1062603yv = this.mViewPager;
        if (c1062603yv != null) {
            c1062603yv.setCurrentItem(i, false);
        }
    }

    public final void onSelectPage(Js2NativeEvent js2NativeEvent) throws Resources.NotFoundException {
        XReadableMap params = js2NativeEvent.getParams();
        if (params == null) {
            return;
        }
        selectPage(params.getInt("page_index"));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        C16KF c16kf = this.mPagerAdapter;
        if (c16kf != null) {
            c16kf.d = i;
            int size = c16kf.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                final C16KD c16kd = c16kf.c.get(i2);
                if (c16kd != null) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    if (i2 == i) {
                        c16kd.LJJ();
                        objectRef.element = "onPageSelected";
                    } else {
                        objectRef.element = "onPageUnselect";
                    }
                    c16kd.onEvent(new IEvent(objectRef, c16kd) { // from class: X.16KG
                        public final JSONObject LIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return "lynx_publish_page_event";
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("action", objectRef.element);
                            jSONObject.put("curTag", c16kd.getPageTag());
                            this.LIZ = jSONObject;
                        }
                    });
                }
            }
        }
    }

    public final void showPopWidget(Js2NativeEvent js2NativeEvent) {
        String str;
        String string;
        XReadableMap params = js2NativeEvent.getParams();
        if (params == null || this.mFloatBallView == null) {
            return;
        }
        String string2 = params.getString("status");
        int i = params.getInt("bottom");
        int i2 = params.getInt("right");
        String string3 = params.getString("schema");
        String string4 = params.getString("poi_toolbox_extra");
        if (Intrinsics.areEqual(string2, "open")) {
            BulletCardView bulletCardView = this.mFloatBallView;
            if (bulletCardView != null) {
                bulletCardView.setVisibility(0);
            }
            BulletCardView bulletCardView2 = this.mFloatBallView;
            if (bulletCardView2 != null) {
                ViewExtensionFunctionsKt.setMargin(bulletCardView2, 0, 0, (int) UIUtils.dip2Px(getContext(), i2), (int) UIUtils.dip2Px(getContext(), i));
            }
            BulletCardView bulletCardView3 = this.mFloatBallView;
            if (bulletCardView3 != null && bulletCardView3.getCurrentUri() != null) {
                BulletCardView bulletCardView4 = this.mFloatBallView;
                if (bulletCardView4 != null) {
                    bulletCardView4.reLoadUri();
                }
            } else {
                BulletContextManager companion = BulletContextManager.Companion.getInstance();
                if (string3 == null) {
                    str = "";
                } else {
                    str = string3;
                }
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                BulletContext orCreateContext = companion.getOrCreateContext("default_bid", uri, null, false, null);
                BulletContainerContext containerContext = orCreateContext.getContainerContext();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (orCreateContext.getContainerContext().getGlobalProps() != null) {
                    Map<String, Object> globalProps = orCreateContext.getContainerContext().getGlobalProps();
                    Intrinsics.checkNotNull(globalProps);
                    linkedHashMap.putAll(globalProps);
                }
                HashMap<String, Object> map = this.mGlobalProps;
                if (map != null) {
                    Intrinsics.checkNotNull(map);
                    linkedHashMap.putAll(map);
                    linkedHashMap.put("tabs", FormatExtensionKtKt.toJSONString(this.mPages));
                    Bundle arguments = getArguments();
                    if (arguments == null || (string = arguments.getString("arg_spu_tab_schema", "")) == null) {
                        string = "";
                    }
                    linkedHashMap.put("spuPageSchema", string);
                    linkedHashMap.put("poi_toolbox_extra", string4);
                }
                containerContext.setGlobalProps(linkedHashMap);
                BulletCardView bulletCardView5 = this.mFloatBallView;
                if (bulletCardView5 != null) {
                    if (string3 == null) {
                        string3 = "";
                    }
                    Uri uri2 = Uri.parse(string3);
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                    bulletCardView5.loadUri(uri2, null, orCreateContext, null, new IBulletLifeCycle.Base() { // from class: X.16KK
                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadUriSuccess(Uri uri3, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri3, "uri");
                            super.onLoadUriSuccess(uri3, iKitViewService);
                        }
                    });
                }
            }
            BulletCardView bulletCardView6 = this.mFloatBallView;
            if (bulletCardView6 != null) {
                bulletCardView6.requestLayout();
                return;
            }
            return;
        }
        BulletCardView bulletCardView7 = this.mFloatBallView;
        if (bulletCardView7 == null) {
            return;
        }
        bulletCardView7.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        HashMap<String, Object> map;
        Object obj;
        Boolean bool;
        boolean zBooleanValue;
        Boolean boolValueOf;
        String string;
        Object obj2;
        String str;
        Map map2;
        String string2;
        Object obj3;
        String schema;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("arg_global_props");
        } else {
            serializable = null;
        }
        if (serializable instanceof HashMap) {
            map = (HashMap) serializable;
        } else {
            map = null;
        }
        this.mGlobalProps = map;
        if (map != null) {
            map.put("is_new_path", 1);
        }
        HashMap<String, Object> map3 = this.mGlobalProps;
        if (map3 != null) {
            obj = map3.get("from_jsb");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.fromJsb = zBooleanValue;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            boolValueOf = Boolean.valueOf(arguments2.getBoolean("arg_show_spu_tab", false));
        } else {
            boolValueOf = null;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string = arguments3.getString("arg_spu_tab_schema", "");
        } else {
            string = null;
        }
        PoiVideoSetting.LIZ.getClass();
        List<PublishPageItem> listLJIIIIZZ = PoiVideoSetting.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            for (PublishPageItem publishPageItem : listLJIIIIZZ) {
                if (Intrinsics.areEqual(publishPageItem.getType(), "h5") && Intrinsics.areEqual(publishPageItem.getTag(), "productList")) {
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        if (string != null && string.length() != 0) {
                            schema = string;
                        } else {
                            schema = publishPageItem.getSchema();
                        }
                        if (C041T.LIZ(schema)) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("enter_from", "poi_choose_page");
                            this.mPages.add(new PublishPageItem(publishPageItem.getTag(), publishPageItem.getType(), C028L.LIZ(schema, linkedHashMap, null, 12)));
                        }
                    }
                } else if (C041T.LIZ(publishPageItem.getSchema())) {
                    String schema2 = publishPageItem.getSchema();
                    HashMap<String, Object> map4 = this.mGlobalProps;
                    if (map4 != null) {
                        obj2 = map4.get("current_poi_id");
                    } else {
                        obj2 = null;
                    }
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                    } else {
                        str = null;
                    }
                    if (C041T.LIZ(str)) {
                        List<String> list = C028L.LIZ;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        HashMap<String, Object> map5 = this.mGlobalProps;
                        if (map5 != null) {
                            obj3 = map5.get("current_poi_id");
                        } else {
                            obj3 = null;
                        }
                        if (!(obj3 instanceof String) || obj3 == null) {
                            obj3 = "";
                        }
                        linkedHashMap2.put("current_poi_id", obj3);
                        schema2 = C028L.LIZ(schema2, linkedHashMap2, null, 12);
                    }
                    HashMap<String, Object> map6 = this.mGlobalProps;
                    if (map6 != null && Intrinsics.areEqual(map6.get("enable_prefetch"), (Object) 1) && Intrinsics.areEqual(publishPageItem.getTag(), "poiList") && Intrinsics.areEqual(publishPageItem.getType(), "lynx")) {
                        try {
                            Bundle arguments4 = getArguments();
                            if (arguments4 != null && (string2 = arguments4.getString("arg_query_extra_map", "")) != null) {
                                map2 = (Map) GsonProvider.CC.get().getGson().fromJson(string2, new TypeToken<Map<String, Object>>() { // from class: X.01oN
                                }.getType());
                            } else {
                                map2 = null;
                            }
                            String strLIZ = C1183904dO.LIZ(schema2, C16KM.LIZ(), this.mGlobalProps, map2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("PrefetchV2, url:");
                            sb.append(strLIZ);
                            ALog.d("SelectPoiFragment", StringBuilderCache.release(sb));
                            PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
                            Uri uri = Uri.parse(strLIZ);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            prefetchV2.prefetchBySchemaUri(uri, null, "default_bid");
                            this.mPages.add(new PublishPageItem(publishPageItem.getTag(), publishPageItem.getType(), strLIZ));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.ly.sel12", "oc", "java/lang/Exception", ProfileManager.VERSION);
                            this.mPages.add(new PublishPageItem(publishPageItem.getTag(), publishPageItem.getType(), schema2));
                        }
                    } else {
                        this.mPages.add(new PublishPageItem(publishPageItem.getTag(), publishPageItem.getType(), schema2));
                    }
                }
            }
        }
        EventCenter.registerJsEventSubscriber("lynx_publish_select_page", this.subscriber);
        EventCenter.registerJsEventSubscriber("lynx_publish_back_press", this.subscriber);
        EventCenter.registerJsEventSubscriber("poi_open_tool_box", this.subscriber);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    private final void initFloatBall(Context context, ViewGroup viewGroup) {
        BulletCardView bulletCardView = new BulletCardView(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletCardView, new ViewGroup.LayoutParams(-2, -2));
        bulletCardView.setVisibility(8);
        ViewExtensionFunctionsKt.setMargin(bulletCardView, 0, 0, 0, 0);
        this.mFloatBallView = bulletCardView;
        viewGroup.addView(bulletCardView);
    }

    private final void initHeaderView(Context context, ViewGroup viewGroup) {
        Object obj;
        String str;
        String string;
        Object obj2;
        PoiVideoSetting.LIZ.getClass();
        String strLJIIJ = PoiVideoSetting.LJIIJ();
        HashMap<String, Object> map = this.mGlobalProps;
        if (map != null) {
            obj = map.get("current_poi_id");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (C041T.LIZ(str)) {
            List<String> list = C028L.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashMap<String, Object> map2 = this.mGlobalProps;
            if (map2 != null) {
                obj2 = map2.get("current_poi_id");
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof String) || obj2 == null) {
                obj2 = "";
            }
            linkedHashMap.put("current_poi_id", obj2);
            strLJIIJ = C028L.LIZ(strLJIIJ, linkedHashMap, null, 12);
        }
        BulletCardView bulletCardView = new BulletCardView(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletCardView, new ViewGroup.LayoutParams(-1, -2));
        BulletContextManager companion = BulletContextManager.Companion.getInstance();
        Uri uri = Uri.parse(strLJIIJ);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        BulletContext orCreateContext = companion.getOrCreateContext("default_bid", uri, null, false, null);
        BulletContainerContext containerContext = orCreateContext.getContainerContext();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (orCreateContext.getContainerContext().getGlobalProps() != null) {
            Map<String, Object> globalProps = orCreateContext.getContainerContext().getGlobalProps();
            Intrinsics.checkNotNull(globalProps);
            linkedHashMap2.putAll(globalProps);
        }
        HashMap<String, Object> map3 = this.mGlobalProps;
        if (map3 != null) {
            Intrinsics.checkNotNull(map3);
            linkedHashMap2.putAll(map3);
            linkedHashMap2.put("tabs", FormatExtensionKtKt.toJSONString(this.mPages));
            linkedHashMap2.put("hide_status_bar", 1);
        }
        containerContext.setGlobalProps(linkedHashMap2);
        try {
            Bundle arguments = getArguments();
            if (arguments != null && (string = arguments.getString("arg_header_title_raw_data", "")) != null) {
                Map map4 = (Map) GsonProvider.CC.get().getGson().fromJson(string, new TypeToken<Map<String, Object>>() { // from class: X.01oM
                }.getType());
                if (map4 != null) {
                    C1526220pi5 lynxContext = orCreateContext.getLynxContext();
                    LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
                    lynxInitDataWrapper.put("server_data", map4);
                    lynxContext.LIZIZ = lynxInitDataWrapper;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.ly.sel12", "inheav", "java/lang/Exception", ProfileManager.VERSION);
        }
        Uri uri2 = Uri.parse(strLJIIJ);
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        bulletCardView.loadUri(uri2, null, orCreateContext, null, new IBulletLifeCycle.Base() { // from class: X.16KJ
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri3, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri3, "uri");
                super.onLoadUriSuccess(uri3, iKitViewService);
                this.a.tryHideDebugTag();
            }
        });
        this.mHeadView = bulletCardView;
        viewGroup.addView(bulletCardView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.03yv, android.view.View, androidx.viewpager.widget.ViewPager] */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2902, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t1s)) != 0) {
            ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t1t);
            if (viewGroup3 == null) {
                return new View(getContext());
            }
            final Context context = getContext();
            if (context != null) {
                initHeaderView(context, viewGroup2);
                ?? r3 = new ViewPager(context) { // from class: X.03yv
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
                    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                        if (Boolean.FALSE != null) {
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                                    v2.LIZIZ(false, motionEvent, this);
                                    return false;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.ly.SelectPoiViewPager", "com_ss_android_ugc_aweme_poi_anchor_poi_publish_lynx_SelectPoiViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return false;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // androidx.viewpager.widget.ViewPager, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.ly.SelectPoiViewPager", "com_ss_android_ugc_aweme_poi_anchor_poi_publish_lynx_SelectPoiViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, new ViewGroup.LayoutParams(-1, -1));
                r3.setOffscreenPageLimit(this.mPages.size() - 1);
                r3.addOnPageChangeListener(this);
                C16KF c16kf = new C16KF();
                this.mPagerAdapter = c16kf;
                c16kf.b = this.mGlobalProps;
                List<PublishPageItem> pages = this.mPages;
                Intrinsics.checkNotNullParameter(pages, "pages");
                c16kf.a = pages;
                r3.setAdapter(c16kf);
                this.mViewPager = r3;
                viewGroup2.addView(r3);
                initFloatBall(context, viewGroup3);
            }
            selectPage(0);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return new View(getContext());
    }
}
