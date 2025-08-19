package com.ss.android.ugc.aweme.commercialize.search;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1491105lq;
import X.C1491305ls;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.commercialize.model.SearchCommerceInfoStruct;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes23.dex */
public final class SearchMixCommerceViewMoreActivity extends AmeSSActivity {
    public List<? extends SearchCommerceInfoStruct> b;
    public Map<Integer, View> a = new LinkedHashMap();
    public Function1<? super String, Unit> c = AFLambdaS354S0000000_2.get$arr$(110);
    public Function1<? super SearchCommerceInfoStruct, Unit> d = AFLambdaS354S0000000_2.get$arr$(112);
    public Function1<? super SearchCommerceInfoStruct, Unit> e = AFLambdaS354S0000000_2.get$arr$(111);

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.destroy();
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.SearchMixCommerceViewMoreActivity", "com_ss_android_ugc_aweme_commercialize_search_SearchMixCommerceViewMoreActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.sea.SearchMixCommerceViewMoreActivity", "com_ss_android_ugc_aweme_commercialize_search_SearchMixCommerceViewMoreActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        if (!OSUtils.isEMUI3_0() && !OSUtils.isEMUI3_1() && getWindow() != null && Build.VERSION.SDK_INT >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.init();
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onReceiveEvent(C1491105lq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object obj;
        List<? extends SearchCommerceInfoStruct> listEmptyList;
        Object obj2;
        CharSequence charSequence;
        String name = SearchMixCommerceViewMoreActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3119);
        _$_findCachedViewById(R.id.y0b).getLayoutParams().height = UIUtils.getStatusBarHeight(this);
        EventBusWrapper.register(this);
        Bundle extras = getIntent().getExtras();
        final List<? extends SearchCommerceInfoStruct> list = null;
        if (extras != null) {
            obj = extras.get("list");
        } else {
            obj = null;
        }
        if (!(obj instanceof List) || (listEmptyList = (List) obj) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
        this.b = listEmptyList;
        TextView textView = (TextView) _$_findCachedViewById(R.id.oxz);
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            obj2 = extras2.get(MiPushMessage.KEY_TITLE);
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof CharSequence) || (charSequence = (CharSequence) obj2) == null) {
            charSequence = "";
        }
        textView.setText(charSequence);
        ((RecyclerView) _$_findCachedViewById(R.id.ut2)).setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.ut2);
        List<? extends SearchCommerceInfoStruct> list2 = this.b;
        if (list2 != null) {
            list = list2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("list");
        }
        final Function1<? super String, Unit> function1 = this.c;
        final Function1<? super SearchCommerceInfoStruct, Unit> function12 = this.d;
        final Function1<? super SearchCommerceInfoStruct, Unit> function13 = this.e;
        recyclerView.setAdapter(new RecyclerView.Adapter<C1491305ls>(list, function1, function12, function13) { // from class: X.05lr
            public final List<SearchCommerceInfoStruct> a;
            public final Function1<String, Unit> b;
            public final Function1<SearchCommerceInfoStruct, Unit> c;
            public final Function1<SearchCommerceInfoStruct, Unit> d;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d311a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1491305ls(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c, this.d);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C1491305ls holder = (C1491305ls) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                SearchCommerceInfoStruct info = this.a.get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(info, "info");
                FrescoHelper.bindImage(holder.d, info.icon);
                DmtTextView dmtTextView = holder.e;
                String str = info.title;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                dmtTextView.setText(str);
                DmtTextView dmtTextView2 = holder.f;
                String str3 = info.desc;
                if (str3 != null) {
                    str2 = str3;
                }
                dmtTextView2.setText(str2);
                String str4 = info.btnText;
                if (str4 != null && str4.length() > 0) {
                    holder.h.setVisibility(0);
                    holder.g.setText(info.btnText);
                } else {
                    holder.h.setVisibility(8);
                }
                holder.b.invoke(info);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(holder, info, 393));
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(function1, "click");
                Intrinsics.checkNotNullParameter(function12, "mobViewMoreShow");
                Intrinsics.checkNotNullParameter(function13, "mobViewMoreClick");
                this.a = list;
                this.b = function1;
                this.c = function12;
                this.d = function13;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.oxt), new ACListenerS40S0100000_2(this, 1684));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SearchMixCommerceViewMoreActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
