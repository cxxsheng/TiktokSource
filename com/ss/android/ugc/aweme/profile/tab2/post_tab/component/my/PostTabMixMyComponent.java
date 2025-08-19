package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my;

import X.AbstractC20800816Lb;
import X.C039G;
import X.C08E1;
import X.C0O4K;
import X.C0XNL;
import X.C10Z3;
import X.C10Z4;
import X.C1314304yQ;
import X.C19308210Yz;
import X.C1DZD;
import X.C2037907rq;
import X.C20800716La;
import X.InterfaceC19307810Yv;
import X.InterfaceC19509511Ek;
import X.InterfaceC2263461Dbp;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS43S0100000_6;
import Y.AUListenerS208S0200000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.util.UrlUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mix.experiment.CompilationCreationTipExperiment;
import com.ss.android.ugc.aweme.mix.service.MixInternalService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.ProfileMixListViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MixTipManger;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PostTabMixMyComponent extends AbsTabComponent implements InterfaceC2263461Dbp {
    public static final /* synthetic */ Collection j;
    public ViewStub e;
    public View f;
    public boolean g;
    public C08E1 h;
    public boolean i;

    static {
        ArrayList arrayList = new ArrayList(4);
        j = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabMixMyComponent";
    }

    public final void LJIIIZ() {
        Context context;
        String strAddParamsToURL = UrlUtils.addParamsToURL(C10Z3.LIZ().LJFF(), new HashMap<String, String>() { // from class: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabMixMyComponent$jumpToCreatePage$params$1
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, String>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, String>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<String> getValues() {
                return super.values();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<String> values() {
                return getValues();
            }

            {
                String uid = AccountProxyService.userService().getCurUser().getUid();
                if (uid != null) {
                    put("user_id", uid);
                }
                put("block_back_press", ProfileManager.VERSION);
                put("enter_from", "personal_homepage");
                put("hybrid_sdk_version", "bullet");
                put("is_recommend_compilation_show", ProfileManager.VERSION);
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            public /* bridge */ String get(String str) {
                return (String) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsValue((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ String get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ String remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ String remove(String str) {
                return (String) super.remove((Object) str);
            }

            public /* bridge */ String getOrDefault(String str, String str2) {
                return (String) super.getOrDefault((Object) str, str2);
            }

            public /* bridge */ boolean remove(String str, String str2) {
                return super.remove((Object) str, (Object) str2);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (String) obj2);
            }

            public final /* bridge */ String getOrDefault(Object obj, String str) {
                if (!(obj instanceof String)) {
                    return str;
                }
                return getOrDefault((String) obj, str);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof String)) {
                    return false;
                }
                return remove((String) obj, (String) obj2);
            }
        });
        if (!TextUtils.isEmpty(strAddParamsToURL)) {
            Fragment fragment = this.b;
            if (fragment != null) {
                context = fragment.getContext();
            } else {
                context = null;
            }
            SmartRouter.buildRoute(context, strAddParamsToURL).open();
            MixTipManger.LJ();
            LJIIJ(true);
        }
    }

    @Override // X.InterfaceC2263461Dbp
    public final void initData() {
        FragmentActivity activity;
        Fragment fragment = this.b;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            ((C2037907rq) ViewModelProviders.of(activity).get(C2037907rq.class)).a.observe(activity, new C1314304yQ(new ALambdaS890S0100000_6(this, 702)));
        }
    }

    @Override // X.InterfaceC2263461Dbp
    public final boolean KT0() {
        FragmentActivity activity;
        Boolean value;
        Fragment fragment = this.b;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            Lazy lazy = MixTipManger.LIZ;
            boolean zLIZJ = MixTipManger.LIZJ();
            User curUser = AccountProxyService.userService().getCurUser();
            if (MixInternalService.LJIIIIZZ().LIZLLL() && (((value = ((C2037907rq) ViewModelProviders.of(activity).get(C2037907rq.class)).a.getValue()) == null || !value.booleanValue()) && ((curUser == null || curUser.getMixCount() <= 0) && zLIZJ && curUser != null && curUser.getMixCreatePermission() == 1))) {
                Keva kevaLIZ = MixTipManger.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mix_tip_show_frequency_of");
                String strLIZIZ = MixTipManger.LIZIZ();
                String str = "";
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                sb.append(strLIZIZ);
                int i = kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
                Keva kevaLIZ2 = MixTipManger.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mix_tip_click_frequency_of");
                String strLIZIZ2 = MixTipManger.LIZIZ();
                if (strLIZIZ2 == null) {
                    strLIZIZ2 = "";
                }
                sb2.append(strLIZIZ2);
                int i2 = kevaLIZ2.getInt(StringBuilderCache.release(sb2), 0);
                if (C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
                    Keva kevaLIZ3 = MixTipManger.LIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("mix_tip_close_from");
                    String strLIZIZ3 = MixTipManger.LIZIZ();
                    if (strLIZIZ3 != null) {
                        str = strLIZIZ3;
                    }
                    sb3.append(str);
                    long j2 = kevaLIZ3.getLong(StringBuilderCache.release(sb3), 0L);
                    if ((j2 == 0 || (System.currentTimeMillis() - j2) / 1000 >= CompilationCreationTipExperiment.LIZ().LIZIZ() * 86400) && i < 10 && i2 < 3) {
                        return true;
                    }
                } else if (i < 3 && i2 < 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean LJIIL() {
        SmartImageView smartImageView;
        TextView textView;
        TextView textView2;
        DuxButton duxButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Object objFirstOrNull;
        List<String> urlList;
        View viewInflate;
        C08E1 c08e1 = this.h;
        if (c08e1 == null) {
            return false;
        }
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        String string = null;
        if (this.f == null) {
            ViewStub viewStub = this.e;
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d2b63);
            }
            ViewStub viewStub2 = this.e;
            if (viewStub2 != null && (viewInflate = viewStub2.inflate()) != null) {
                ProfileDarkBgExp.LIZ(viewInflate);
            } else {
                viewInflate = null;
            }
            this.f = viewInflate;
        }
        View view = this.f;
        if (view != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vh__res_0x7f0a8d16);
        } else {
            smartImageView = null;
        }
        View view2 = this.f;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vh__res_0x7f0a8d19);
        } else {
            textView = null;
        }
        View view3 = this.f;
        if (view3 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.vh__res_0x7f0a8d18);
        } else {
            textView2 = null;
        }
        View view4 = this.f;
        if (view4 != null) {
            duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.j3k);
        } else {
            duxButton = null;
        }
        View view5 = this.f;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.c_x_res_0x7f0a19ab);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (smartImageView != null) {
            UrlModel urlModelLIZ = c08e1.LIZ();
            if (urlModelLIZ != null && (urlList = urlModelLIZ.getUrlList()) != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
            } else {
                objFirstOrNull = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(objFirstOrNull);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        if (textView != null) {
            String strLIZIZ = c08e1.LIZIZ();
            if (!StringUtilsKt.isNonNullOrEmpty(strLIZIZ) || strLIZIZ == null) {
                strLIZIZ = "你有可以创建的合集";
            }
            textView.setText(strLIZIZ);
        }
        if (textView2 != null) {
            String strLIZJ = c08e1.LIZJ();
            if (!StringUtilsKt.isNonNullOrEmpty(strLIZJ) || strLIZJ == null) {
                strLIZJ = "有机会提高播放量";
            }
            textView2.setText(strLIZJ);
        }
        View view6 = this.f;
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS16S0200000_2(view6, this, 901));
        }
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2(duxButton, this, 902));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f116d9e);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 560));
        }
        qz0(0, this.f);
        if (interfaceC19307810Yv != null) {
            interfaceC19307810Yv.vf();
        }
        MixTipManger.LJFF(true);
        LJIIJ(false);
        return true;
    }

    @Override // X.InterfaceC2263461Dbp
    public final boolean cv0() {
        FragmentActivity activity;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String string;
        String string2;
        Resources resources;
        String string3;
        View viewInflate;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null) {
            interfaceC19307810Yv.py();
        }
        Fragment fragment = this.b;
        ForegroundColorSpan foregroundColorSpan = null;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        if (activity == null) {
            return false;
        }
        if (!KT0()) {
            qz0(8, this.f);
            return false;
        }
        if (C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
            if (this.h == null) {
                this.i = true;
                return true;
            }
            return LJIIL();
        }
        if (this.f == null) {
            ViewStub viewStub = this.e;
            if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
                ProfileDarkBgExp.LIZ(viewInflate);
            } else {
                viewInflate = null;
            }
            this.f = viewInflate;
        }
        View view = this.f;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3md_res_0x7f0ac050);
        } else {
            textView = null;
        }
        View view2 = this.f;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.iv_close);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
                if (context != null) {
                    string3 = context.getString(R.string.__res_0x7f116d9e);
                } else {
                    string3 = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(string3);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        int autoMixCount = AccountProxyService.userService().getCurUser().getAutoMixCount();
        Fragment fragment2 = this.b;
        if (fragment2 != null) {
            string = fragment2.getString(R.string.__res_0x7f116e4f, Integer.valueOf(autoMixCount));
        } else {
            string = null;
        }
        Fragment fragment3 = this.b;
        if (fragment3 != null) {
            string2 = fragment3.getString(R.string.__res_0x7f116f2e);
        } else {
            string2 = null;
        }
        SpannableString spannableString = new SpannableString(string2);
        Fragment fragment4 = this.b;
        if (fragment4 != null && (resources = fragment4.getResources()) != null) {
            foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060180));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, spannableString.length(), 18);
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(string).append((CharSequence) spannableString);
        if (textView != null) {
            textView.setText(spannableStringBuilderAppend);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabMixMyComponent$tryShowMixTipView$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, PostTabMixMyComponent$tryShowMixTipView$3.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(PostTabMixMyComponent$tryShowMixTipView$3 postTabMixMyComponent$tryShowMixTipView$3, View view3) {
                    Context context2;
                    postTabMixMyComponent$tryShowMixTipView$3.getClass();
                    String strAddParamsToURL = UrlUtils.addParamsToURL(C10Z3.LIZ().LJ(), new HashMap<String, String>() { // from class: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabMixMyComponent$tryShowMixTipView$3$params$1
                        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                        public final /* bridge */ Set<Map.Entry<String, String>> entrySet() {
                            return getEntries();
                        }

                        public /* bridge */ Set<Map.Entry<String, String>> getEntries() {
                            return super.entrySet();
                        }

                        public /* bridge */ Set<String> getKeys() {
                            return super.keySet();
                        }

                        public /* bridge */ int getSize() {
                            return super.size();
                        }

                        public /* bridge */ Collection<String> getValues() {
                            return super.values();
                        }

                        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                        public final /* bridge */ Set<String> keySet() {
                            return getKeys();
                        }

                        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                        public final /* bridge */ int size() {
                            return getSize();
                        }

                        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                        public final /* bridge */ Collection<String> values() {
                            return getValues();
                        }

                        {
                            String uid = AccountProxyService.userService().getCurUser().getUid();
                            if (uid != null) {
                                put("user_id", uid);
                            }
                            put("enter_from", "personal_homepage");
                        }

                        public /* bridge */ boolean containsKey(String str) {
                            return super.containsKey((Object) str);
                        }

                        public /* bridge */ boolean containsValue(String str) {
                            return super.containsValue((Object) str);
                        }

                        public /* bridge */ String get(String str) {
                            return (String) super.get((Object) str);
                        }

                        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                        public final /* bridge */ boolean containsKey(Object obj) {
                            if (!(obj instanceof String)) {
                                return false;
                            }
                            return containsKey((String) obj);
                        }

                        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                        public final /* bridge */ boolean containsValue(Object obj) {
                            if (!(obj instanceof String)) {
                                return false;
                            }
                            return containsValue((String) obj);
                        }

                        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                        public final /* bridge */ /* synthetic */ Object get(Object obj) {
                            if (!(obj instanceof String)) {
                                return null;
                            }
                            return get((String) obj);
                        }

                        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                            if (!(obj instanceof String)) {
                                return null;
                            }
                            return remove((String) obj);
                        }

                        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                        public final /* bridge */ String get(Object obj) {
                            if (!(obj instanceof String)) {
                                return null;
                            }
                            return get((String) obj);
                        }

                        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                        public final /* bridge */ String remove(Object obj) {
                            if (!(obj instanceof String)) {
                                return null;
                            }
                            return remove((String) obj);
                        }

                        public /* bridge */ String remove(String str) {
                            return (String) super.remove((Object) str);
                        }

                        public /* bridge */ String getOrDefault(String str, String str2) {
                            return (String) super.getOrDefault((Object) str, str2);
                        }

                        public /* bridge */ boolean remove(String str, String str2) {
                            return super.remove((Object) str, (Object) str2);
                        }

                        @Override // java.util.HashMap, java.util.Map
                        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                            if (!(obj instanceof String)) {
                                return obj2;
                            }
                            return getOrDefault((String) obj, (String) obj2);
                        }

                        public final /* bridge */ String getOrDefault(Object obj, String str) {
                            if (!(obj instanceof String)) {
                                return str;
                            }
                            return getOrDefault((String) obj, str);
                        }

                        @Override // java.util.HashMap, java.util.Map
                        public final /* bridge */ boolean remove(Object obj, Object obj2) {
                            if (!(obj instanceof String) || !(obj2 instanceof String)) {
                                return false;
                            }
                            return remove((String) obj, (String) obj2);
                        }
                    });
                    String simpleName = null;
                    if (!TextUtils.isEmpty(strAddParamsToURL)) {
                        Fragment fragment5 = postTabMixMyComponent$tryShowMixTipView$3.a.b;
                        if (fragment5 != null) {
                            context2 = fragment5.getContext();
                        } else {
                            context2 = null;
                        }
                        SmartRouter.buildRoute(context2, strAddParamsToURL).open();
                        MixTipManger.LJ();
                        Keva kevaLIZ = MixTipManger.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mix_tip_click_frequency_of");
                        String strLIZIZ = MixTipManger.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        sb.append(strLIZIZ);
                        if (kevaLIZ.getInt(StringBuilderCache.release(sb), 0) >= 2) {
                            PostTabMixMyComponent postTabMixMyComponent = postTabMixMyComponent$tryShowMixTipView$3.a;
                            postTabMixMyComponent.qz0(8, postTabMixMyComponent.f);
                        }
                        postTabMixMyComponent$tryShowMixTipView$3.a.getClass();
                        PostTabMixMyComponent.LJIIJ(true);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(postTabMixMyComponent$tryShowMixTipView$3.toString());
                            sb2.append(',');
                            if (view3 != null) {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.com3.my.PostTabMixMyComponent$tryShowMixTipView$3", "com_ss_android_ugc_aweme_profile_tab2_post_tab_component_my_PostTabMixMyComponent$tryShowMixTipView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 559));
        qz0(0, this.f);
        LJIIJ(false);
        if (interfaceC19307810Yv != null) {
            interfaceC19307810Yv.vf();
        }
        MixTipManger.LJFF(true);
        return true;
    }

    public static void LJIIJ(boolean z) {
        String str;
        if (z) {
            str = "compilation_create_icon_click";
        } else {
            str = "compilation_create_icon_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUser().getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabMixMyComponent", "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabMixMyComponent", "mobCreationIconShowOrClick", "(Z)V", "0");
    }

    @Subscribe
    public final void onAppMixOperation(AbstractC20800816Lb abstractC20800816Lb) {
        User curUser;
        int recMixCount;
        C1DZD c1dzdPy;
        PandaLog.LIZLLL("PostTabFragment2TAG", "onAppMixOperation()");
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        String userId = null;
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
            userId = c1dzdPy.getUserId();
        }
        if (!TextUtils.isEmpty(userId)) {
            this.g = true;
            if (C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ()) && (abstractC20800816Lb instanceof C20800716La) && (curUser = AccountProxyService.userService().getCurUser()) != null && (recMixCount = curUser.getRecMixCount()) > 0) {
                curUser.setRecMixCount(recMixCount - 1);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.ability.interf.IAbility] */
    @Override // X.InterfaceC2263461Dbp
    public final void qz0(int i, final View view) {
        final PostAwemeAdapter awemeAdapter;
        final ProfileViewModel profileViewModelMh;
        FrameLayout.LayoutParams layoutParams;
        int i2;
        C1DZD c1dzdPy;
        if (view == null) {
            return;
        }
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        final ViewGroup viewGroupO3 = null;
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
            viewGroupO3 = c1dzdPy.o3();
            awemeAdapter = c1dzdPy.getAwemeAdapter();
            profileViewModelMh = c1dzdPy.Mh();
        } else {
            awemeAdapter = null;
            profileViewModelMh = null;
        }
        if (i != 0) {
            if (i == 8) {
                view.setVisibility(8);
                if (viewGroupO3 == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = viewGroupO3.getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null && (i2 = layoutParams.topMargin) != 0) {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, 0);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(layoutParams, viewGroupO3, 35));
                    valueAnimatorOfInt.setDuration(300L);
                    valueAnimatorOfInt.start();
                    return;
                }
                return;
            }
            return;
        }
        if (viewGroupO3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10XI
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    FrameLayout.LayoutParams layoutParams3;
                    MutableLiveData<Integer> mutableLiveDataYk1;
                    int iRoundToInt;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(view.getViewTreeObserver(), this);
                    ViewGroup.LayoutParams layoutParams4 = viewGroupO3.getLayoutParams();
                    Boolean boolValueOf = null;
                    if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams4) != null) {
                        layoutParams3.topMargin = view.getHeight();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupO3, layoutParams3);
                        FragmentActivity fragmentActivityLIZLLL = this.LIZLLL();
                        if (fragmentActivityLIZLLL != null) {
                            PostAwemeAdapter postAwemeAdapter = awemeAdapter;
                            View view2 = view;
                            ProfileMixListViewModel.Companion.getClass();
                            ProfileMixListViewModel profileMixListViewModelLIZ = ProfileMixListViewModel.Companion.LIZ(fragmentActivityLIZLLL);
                            if (profileMixListViewModelLIZ != null && (mutableLiveDataYk1 = profileMixListViewModelLIZ.Yk1()) != null) {
                                if (postAwemeAdapter != null) {
                                    boolValueOf = Boolean.valueOf(postAwemeAdapter.LLZ());
                                }
                                if (C098S.LIZIZ(boolValueOf)) {
                                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                } else {
                                    iRoundToInt = 0;
                                }
                                mutableLiveDataYk1.postValue(Integer.valueOf(iRoundToInt + view2.getHeight()));
                            }
                        }
                    }
                }
            });
            view.setVisibility(0);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = LIZJ(InterfaceC19509511Ek.class);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.10Yy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC19509511Ek interfaceC19509511Ek = objectRef.element;
                if (interfaceC19509511Ek != null) {
                    interfaceC19509511Ek.n50(awemeAdapter, profileViewModelMh, this.b);
                }
            }
        });
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.10Yx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC19509511Ek interfaceC19509511Ek = objectRef.element;
                if (interfaceC19509511Ek != null) {
                    interfaceC19509511Ek.q10(awemeAdapter, this.b);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C10Z4 c10z4;
        FragmentActivity activity;
        ViewStub viewStub = null;
        if (i == 101) {
            EventBus.getDefault().register(this);
            Fragment fragment = this.b;
            if (fragment == null || (activity = fragment.getActivity()) == null || !KT0() || !C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, null, new PostTabMixMyComponent$onCreate$1(this, null), 3, null);
            return;
        }
        if (i == 102) {
            if ((c039g instanceof C10Z4) && (c10z4 = (C10Z4) c039g) != null) {
                View view = c10z4.LIZ;
                if (view != null) {
                    viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y___res_0x7f0aa522);
                }
                this.e = viewStub;
                return;
            }
            return;
        }
        if (i == 103) {
            if (this.g) {
                this.g = false;
                InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
                if (interfaceC19307810Yv != null) {
                    interfaceC19307810Yv.tryRefreshList();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 104) {
            EventBus.getDefault().unregister(this);
        }
    }
}
