package com.ss.android.ugc.aweme.emoji.store.author;

import X.AbstractActivityC1297010jkO;
import X.C0BCD;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1741860vJt;
import X.C1742490vKu;
import X.C1742540vKz;
import X.C1742960vLf;
import X.C1883590z0U;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.emoji.store.ListViewModel;
import com.ss.android.ugc.aweme.emoji.store.StoreManager;
import com.ss.android.ugc.aweme.emoji.store.author.AuthorEmojiListActivity;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class AuthorEmojiListActivity extends AbstractActivityC1297010jkO implements InterfaceC1512505pI {
    public static final /* synthetic */ int q = 0;
    public C1742490vKu j;
    public String k;
    public Author l;

    /* renamed from: m, reason: collision with root package name */
    public int f9695m;
    public String n;
    public boolean o;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 83));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 77));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 75));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 78));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 76));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 79));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 81));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 82));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 84));

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        ((ListViewModel) this.p.getValue()).cl1(this);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1742540vKz c1742540vKz = (C1742540vKz) this.p.getValue();
        c1742540vKz.dl1(c1742540vKz.f, this.k, true);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.o) {
            C1742490vKu c1742490vKu = this.j;
            if (c1742490vKu != null) {
                c1742490vKu.notifyDataSetChanged();
            }
            this.o = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.sto.aut17.aut59", "com_ss_android_ugc_aweme_emoji_store_author_AuthorEmojiListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.em.sto.aut17.aut59", "com_ss_android_ugc_aweme_emoji_store_author_AuthorEmojiListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        String avatarUrl;
        LoadParams.Builder builder = new LoadParams.Builder((RemoteImageView) this.d.getValue());
        Author author = this.l;
        String name = null;
        if (author != null) {
            avatarUrl = author.getAvatarUrl();
        } else {
            avatarUrl = null;
        }
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LIZJ = avatarUrl;
        loadParams.LJI = true;
        C1883590z0U.LIZIZ(builder.LIZ());
        TextView textView = (TextView) this.e.getValue();
        Author author2 = this.l;
        if (author2 != null) {
            name = author2.getName();
        }
        textView.setText(name);
        Author author3 = this.l;
        if (author3 != null && author3.getNotFromAweme()) {
            ((View) this.f.getValue()).setVisibility(8);
            ((ImageView) this.g.getValue()).setVisibility(8);
        } else {
            ((View) this.f.getValue()).setVisibility(0);
            ((ImageView) this.g.getValue()).setVisibility(0);
        }
    }

    @Subscribe
    public final void onStoreEmojiChange(C1741860vJt c1741860vJt) {
        if (c1741860vJt != null) {
            if (c1741860vJt.LIZIZ == 1 || c1741860vJt.LIZIZ == 2) {
                this.o = true;
            }
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i));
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

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0vKv] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0vKu] */
    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String name = AuthorEmojiListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0f66);
        ((TextTitleBar) this.b.getValue()).getBackBtn().setImageResource(R.drawable.__res_0x7f0873d2);
        ((TextTitleBar) this.b.getValue()).getEndText().setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((TextTitleBar) this.b.getValue()).getBackBtn(), new ACListenerS40S0100000_2(this, 1952));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.c.getValue(), new ACListenerS50S0100000_13(this, 87));
        this.f9695m = getIntent().getIntExtra("call_type", 0);
        Bundle extras = getIntent().getExtras();
        Author author = null;
        if (extras != null) {
            string = extras.getString("chat_type");
        } else {
            string = null;
        }
        this.n = string;
        ((RecyclerView) this.h.getValue()).setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.j = new BaseAdapter<Resources>(this.f9695m, new C0BCD() { // from class: X.0vKv
            @Override // X.C0BCD
            public final void LJ() {
            }

            @Override // X.C0BCD
            public final void LIZJ(Resources resources) {
                if (resources != null) {
                    AuthorEmojiListActivity authorEmojiListActivity = this.LIZ;
                    EmojiBusinessMobHelper.LIZJ(resources.getId(), "author_list", null, null, false);
                    C1742300vKb.LIZ(authorEmojiListActivity.f9695m, resources.getId(), authorEmojiListActivity, authorEmojiListActivity.n, null, false);
                }
            }

            @Override // X.C0BCD
            public final void LIZIZ(int i, Resources resources) {
                boolean z;
                if (resources != null && resources.isAdd()) {
                    StoreManager.LJFF(resources, new ALambdaS134S0101000_34(this.LIZ, i, 0));
                    return;
                }
                AuthorEmojiListActivity authorEmojiListActivity = this.LIZ;
                if (authorEmojiListActivity.f9695m == 0) {
                    z = true;
                } else {
                    z = false;
                }
                StoreManager.LIZ(new ALambdaS134S0101000_34(authorEmojiListActivity, i, 1), authorEmojiListActivity, resources, "author_list", z, i);
            }

            @Override // X.C0BCD
            public final void LIZ(int i, View v, Emoji emoji) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(emoji, "emoji");
            }

            @Override // X.C0BCD
            public final void LIZLLL(Resources resources, int i, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                LIZIZ(i, resources);
            }
        }) { // from class: X.0vKu
            public final int x;
            public final C0BCD y;

            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                if (holder instanceof C0BCB) {
                    C0BCB c0bcb = (C0BCB) holder;
                    EmojiBusinessMobHelper.LJJIFFI(this.x, "author_list", c0bcb.i, c0bcb.h);
                }
            }

            {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.x = i;
                this.y = listener;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C0BCB.j;
                C0BCD listener = this.y;
                Intrinsics.checkNotNullParameter(listener, "listener");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f98, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C0BCB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listener);
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x00a2  */
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r7, int r8) {
                /*
                    r6 = this;
                    boolean r0 = r7 instanceof X.C0BCB
                    if (r0 == 0) goto La1
                    X.0BCB r7 = (X.C0BCB) r7
                    java.util.List<T> r0 = r6.mItems
                    java.lang.Object r2 = r0.get(r8)
                    java.lang.String r0 = "get(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                    com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r2 = (com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources) r2
                    r7.getClass()
                    java.lang.String r0 = "model"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    r7.h = r2
                    r7.i = r8
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r7.d
                    java.lang.String r0 = r2.getDisplayName()
                    r1.setText(r0)
                    java.lang.String r0 = r2.getDescription()
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    r3 = 0
                    if (r0 == 0) goto La4
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r7.e
                    r0 = 8
                    r1.setVisibility(r0)
                L3a:
                    com.ss.android.ugc.aweme.emoji.utils.LoadParams$Builder r5 = new com.ss.android.ugc.aweme.emoji.utils.LoadParams$Builder
                    com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r7.c
                    r5.<init>(r0)
                    java.lang.String r1 = r2.getIconUrl()
                    com.ss.android.ugc.aweme.emoji.utils.LoadParams r0 = r5.LIZIZ
                    r0.LIZJ = r1
                    r4 = 1
                    r0.LJI = r4
                    boolean r0 = r2.isAdd()
                    if (r0 == 0) goto La2
                    X.0xzm r0 = com.ss.android.ugc.aweme.im.service.IIMInternalService.Companion
                    r0.getClass()
                    com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = X.C1844710xzm.LIZ()
                    com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getImMainProxy()
                    X.0vQm r0 = r0.userFrescoImCache()
                    boolean r0 = r0.LIZ
                    if (r0 == 0) goto La2
                    r0 = 1
                L68:
                    r5.LIZIZ(r0)
                    com.ss.android.ugc.aweme.emoji.utils.LoadParams r0 = r5.LIZ()
                    X.C1883590z0U.LIZIZ(r0)
                    boolean r0 = r2.isAdd()
                    if (r0 == 0) goto Lb3
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r7.f
                    android.view.View r0 = r7.itemView
                    android.content.Context r1 = r0.getContext()
                    r0 = 2131100056(0x7f060198, float:1.7812483E38)
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
                    r2.setTextColor(r0)
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r7.f
                    android.view.View r0 = r7.itemView
                    android.content.res.Resources r1 = r0.getResources()
                    r0 = 2131831576(0x7f112b18, float:1.9296181E38)
                    java.lang.String r0 = r1.getString(r0)
                    r2.setText(r0)
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r7.f
                    r0.setSelected(r4)
                La1:
                    return
                La2:
                    r0 = 0
                    goto L68
                La4:
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r7.e
                    r0.setVisibility(r3)
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r7.e
                    java.lang.String r0 = r2.getDescription()
                    r1.setText(r0)
                    goto L3a
                Lb3:
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r7.f
                    android.view.View r0 = r7.itemView
                    android.content.Context r1 = r0.getContext()
                    r0 = 2131099796(0x7f060094, float:1.7811955E38)
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
                    r2.setTextColor(r0)
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r7.f
                    android.view.View r0 = r7.itemView
                    android.content.res.Resources r1 = r0.getResources()
                    r0 = 2131831574(0x7f112b16, float:1.9296177E38)
                    java.lang.String r0 = r1.getString(r0)
                    r2.setText(r0)
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r7.f
                    r0.setSelected(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1742490vKu.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }
        };
        ((RecyclerView) this.h.getValue()).setAdapter(this.j);
        C1742490vKu c1742490vKu = this.j;
        if (c1742490vKu != null) {
            c1742490vKu.o = this;
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("author_info");
        if (serializableExtra instanceof Author) {
            author = (Author) serializableExtra;
        }
        this.l = author;
        this.k = getIntent().getStringExtra("author_sec_uid");
        X3();
        ListViewModel.bl1((ListViewModel) this.p.getValue(), this, C1742960vLf.LIZ(AFLambdaS332S0000000_34.get$arr$(77), new ALambdaS897S0100000_13(this, 137), new ALambdaS971S0100000_34(this, 0)), C1742960vLf.LIZ(new ALambdaS865S0100000_34(this, 80), new ALambdaS918S0100000_34(this, 23), new ALambdaS971S0100000_34(this, 1)), 8);
        ((C1742540vKz) this.p.getValue()).dl1(Long.MAX_VALUE, this.k, false);
        EventBusWrapper.register(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AuthorEmojiListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
