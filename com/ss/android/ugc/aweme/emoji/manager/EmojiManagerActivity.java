package com.ss.android.ugc.aweme.emoji.manager;

import X.AbstractActivityC1297010jkO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1741480vJH;
import X.C1741590vJS;
import X.C1742060vKD;
import X.InterfaceC1741560vJP;
import Y.ACListenerS71S0100000_34;
import Y.AObjectS513S0100000_34;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes29.dex */
public class EmojiManagerActivity extends AbstractActivityC1297010jkO implements InterfaceC1741560vJP {
    public static final /* synthetic */ int g = 0;
    public C1741590vJS a;
    public TextTitleBar b;
    public TextView c;
    public TextView d;
    public View e;
    public String f;

    @Override // X.InterfaceC1741560vJP
    public final void C3(String str, List list, boolean z) {
    }

    public final void X3() {
        this.c.setEnabled(false);
        this.c.setAlpha(0.5f);
        this.d.setEnabled(false);
        this.d.setAlpha(0.5f);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EmojiServiceProxy.get().LJIILLIIL();
        C1741480vJH.LIZ.LIZ(this);
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoDarkModeEnable(true);
        immersionBarWith.init();
    }

    public final void Y3() {
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("favorite_emoji_manage");
        this.a.c.clear();
        this.e.setVisibility(0);
        this.a.b = true;
        this.b.getEndText().setText(R.string.__res_0x7f112ad7);
        this.b.getEndText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060156));
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.man.emo19", "com_ss_android_ugc_aweme_emoji_manager_EmojiManagerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.em.man.emo19", "com_ss_android_ugc_aweme_emoji_manager_EmojiManagerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void onGetSelfEmojis(List<Emoji> list) {
        updateData(list);
    }

    public final void updateData(List<Emoji> list) {
        if (!CollectionUtils.isEmpty(list)) {
            this.a.setData(list);
            this.a.notifyDataSetChanged();
            TextTitleBar textTitleBar = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getString(R.string.__res_0x7f113b0d));
            sb.append("(");
            sb.append(list.size());
            sb.append(")");
            textTitleBar.setTitle(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void r0(List<Emoji> list) {
        if (!CollectionUtils.isEmpty(list)) {
            int itemCount = this.a.getItemCount();
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
            int size = (copyOnWriteArrayList.size() + 1) - itemCount;
            if (size > 0) {
                this.a.setData(copyOnWriteArrayList);
                this.a.notifyItemRangeChanged(itemCount, size);
                TextTitleBar textTitleBar = this.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getString(R.string.__res_0x7f113b0d));
                sb.append("(");
                sb.append(copyOnWriteArrayList.size());
                sb.append(")");
                textTitleBar.setTitle(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0f82);
        this.b = (TextTitleBar) findViewById(R.id.title_bar);
        this.e = findViewById(R.id.jo7);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.hl4);
        this.c = (TextView) findViewById(R.id.fvk);
        this.d = (TextView) findViewById(R.id._0r1_res_0x7f0aae3c);
        X3();
        recyclerView.setLayoutManager(new GridLayoutManager(this, 4));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(this) { // from class: X.05Xq
            public final Drawable a;
            public final int b;

            {
                this.a = ContextCompat.getDrawable(this, R.color.__res_0x7f0600f3);
                this.b = (int) (UIUtils.dip2Px(this, 0.5f) + 0.5f);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas canvas, RecyclerView recyclerView2, RecyclerView.State state) {
                int childCount = recyclerView2.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView2, i);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    int left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() - marginLayoutParams.leftMargin;
                    int right = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() + marginLayoutParams.rightMargin + this.a.getIntrinsicWidth();
                    int bottom = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + marginLayoutParams.bottomMargin;
                    this.a.setBounds(left, bottom, right, this.b + bottom);
                    this.a.draw(canvas);
                }
                int childCount2 = recyclerView2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView2, i2);
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                    int top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getTop() - marginLayoutParams2.topMargin;
                    int bottom2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getBottom() + marginLayoutParams2.bottomMargin;
                    int right2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getRight() + marginLayoutParams2.rightMargin;
                    this.a.setBounds(right2, top, this.b + right2, bottom2);
                    this.a.draw(canvas);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, int i, RecyclerView recyclerView2) {
                int spanCount;
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                    spanCount = ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
                } else {
                    spanCount = -1;
                }
                int itemCount = recyclerView2.getAdapter().getItemCount();
                RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
                if (!(layoutManager2 instanceof GridLayoutManager) ? !(!(layoutManager2 instanceof StaggeredGridLayoutManager) || (((StaggeredGridLayoutManager) layoutManager2).getOrientation() != 1 ? (i + 1) % spanCount != 0 : i < itemCount - (itemCount % spanCount))) : i >= itemCount - (itemCount % spanCount)) {
                    rect.set(0, 0, this.a.getIntrinsicWidth(), 0);
                    return;
                }
                RecyclerView.LayoutManager layoutManager3 = recyclerView2.getLayoutManager();
                if (!(layoutManager3 instanceof GridLayoutManager) ? !(!(layoutManager3 instanceof StaggeredGridLayoutManager) || (((StaggeredGridLayoutManager) layoutManager3).getOrientation() != 1 ? i < itemCount - (itemCount % spanCount) : (i + 1) % spanCount != 0)) : (i + 1) % spanCount == 0) {
                    rect.set(0, 0, 0, this.a.getIntrinsicHeight());
                } else {
                    rect.set(0, 0, this.a.getIntrinsicWidth(), this.a.getIntrinsicHeight());
                }
            }
        });
        C1741590vJS c1741590vJS = new C1741590vJS();
        this.a = c1741590vJS;
        String str = this.f;
        if (str != null) {
            c1741590vJS.h = str;
        }
        recyclerView.setAdapter(c1741590vJS);
        this.b.getEndText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b.getStartText(), new ACListenerS71S0100000_34(this, 41));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b.getEndText(), new ACListenerS71S0100000_34(this, 42));
        C1741590vJS c1741590vJS2 = this.a;
        c1741590vJS2.g = new AObjectS513S0100000_34(this, 5);
        c1741590vJS2.a = new C1742060vKD(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS71S0100000_34(this, 43));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS71S0100000_34(this, 44));
        EmojiServiceProxy.get().LJIILLIIL();
        C1741480vJH c1741480vJH = C1741480vJH.LIZ;
        c1741480vJH.LIZIZ(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f = extras.getString("conversation_id");
        }
        EmojiServiceProxy.get().LJIILLIIL();
        List<Emoji> listLJIIJ = c1741480vJH.LJIIJ();
        if (((ArrayList) listLJIIJ).size() > 0) {
            updateData(listLJIIJ);
        } else {
            EmojiServiceProxy.get().LJIILLIIL();
            c1741480vJH.LJIJ();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.InterfaceC1741560vJP
    public final void LLZZ(String str, List list, boolean z) {
        dismissProgressDialog();
        if (z) {
            this.a.c.clear();
            this.c.setText(getString(R.string.__res_0x7f112acf));
            X3();
            this.a.setData(list);
            this.a.notifyDataSetChanged();
            if (CollectionUtils.isEmpty(list)) {
                this.b.setTitle(getString(R.string.__res_0x7f113b0d));
                this.a.b = false;
                this.b.getEndText().setText(R.string.__res_0x7f112aea);
                this.b.getEndText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095));
                this.e.setVisibility(8);
                return;
            }
            TextTitleBar textTitleBar = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getString(R.string.__res_0x7f113b0d));
            sb.append("(");
            sb.append(((CopyOnWriteArrayList) list).size());
            sb.append(")");
            textTitleBar.setTitle(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void l(String str, List list, boolean z) {
        dismissProgressDialog();
        if (z) {
            this.a.c.clear();
            this.c.setText(getString(R.string.__res_0x7f112acf));
            X3();
            this.a.setData(list);
            this.a.notifyDataSetChanged();
            if (CollectionUtils.isEmpty(list)) {
                this.b.setTitle(getString(R.string.__res_0x7f113b0d));
                this.a.b = false;
                this.b.getEndText().setText(R.string.__res_0x7f112aea);
                this.b.getEndText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095));
                this.e.setVisibility(8);
                return;
            }
            TextTitleBar textTitleBar = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getString(R.string.__res_0x7f113b0d));
            sb.append("(");
            sb.append(((CopyOnWriteArrayList) list).size());
            sb.append(")");
            textTitleBar.setTitle(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void p(String str, boolean z, List list, List list2) {
        C1741590vJS c1741590vJS;
        if (z && (c1741590vJS = this.a) != null) {
            c1741590vJS.setData(list);
            this.a.notifyDataSetChanged();
            TextTitleBar textTitleBar = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getString(R.string.__res_0x7f113b0d));
            sb.append("(");
            sb.append(((CopyOnWriteArrayList) list).size());
            sb.append(")");
            textTitleBar.setTitle(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void y3(List<Emoji> list, Emoji emoji, boolean z, String str) {
        C1741590vJS c1741590vJS;
        if (z && (c1741590vJS = this.a) != null) {
            c1741590vJS.setData(list);
            this.a.notifyDataSetChanged();
            TextTitleBar textTitleBar = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getString(R.string.__res_0x7f113b0d));
            sb.append("(");
            sb.append(((CopyOnWriteArrayList) list).size());
            sb.append(")");
            textTitleBar.setTitle(StringBuilderCache.release(sb));
        }
    }
}
