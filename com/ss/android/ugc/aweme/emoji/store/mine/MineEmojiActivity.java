package com.ss.android.ugc.aweme.emoji.store.mine;

import X.AbstractActivityC1297010jkO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1742240vKV;
import X.C1742510vKw;
import X.C1742520vKx;
import X.C1742570vL2;
import X.C1742960vLf;
import X.InterfaceC1642706Oo;
import X.InterfaceC1742640vL9;
import X.InterfaceC1742710vLG;
import X.InterfaceC286970B6m;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS71S0100000_34;
import Y.ACallableS421S0100000_34;
import Y.AContinuationS314S0200000_34;
import Y.AContinuationS679S0100000_34;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiModel;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.store.ListViewModel;
import com.ss.android.ugc.aweme.emoji.store.detail.EmojiResourcesDetailActivity;
import com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS83S0201000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS971S0100000_34;

/* loaded from: classes29.dex */
public final class MineEmojiActivity extends AbstractActivityC1297010jkO implements InterfaceC1742640vL9 {
    public static final /* synthetic */ int n = 0;
    public int b;
    public String c;
    public String d;
    public C1742510vKw h;
    public boolean j;

    /* renamed from: m, reason: collision with root package name */
    public EmojiBottomSheetDeleteDialog f9699m;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 118));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 116));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 117));
    public int i = 1;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 115));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 119));

    public final ItemTouchHelper Y3() {
        return (ItemTouchHelper) this.k.getValue();
    }

    public final RecyclerView Z3() {
        return (RecyclerView) this.f.getValue();
    }

    public final C1742520vKx a4() {
        return (C1742520vKx) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        a4().cl1(this);
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.g.getValue();
    }

    public final TextTitleBar getTitleBar() {
        return (TextTitleBar) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.InterfaceC1742640vL9
    public final int[] LLJILLL() {
        int[] iArr = new int[2];
        int itemCount = 0;
        iArr[0] = 2;
        C1742510vKw c1742510vKw = this.h;
        if (c1742510vKw != null) {
            itemCount = c1742510vKw.getItemCount();
        }
        iArr[1] = itemCount;
        return iArr;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.sto.min73.min144", "com_ss_android_ugc_aweme_emoji_store_mine_MineEmojiActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.em.sto.min73.min144", "com_ss_android_ugc_aweme_emoji_store_mine_MineEmojiActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void c4() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(this, null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.LJFF(getString(R.string.__res_0x7f112af1));
        builder.LIZJ(getString(R.string.__res_0x7f112af0));
        dmtDefaultView.setStatus(builder.build());
        DmtStatusView statusView = getStatusView();
        DmtStatusView.Builder builder2 = new DmtStatusView.Builder(this);
        builder2.setEmptyView(dmtDefaultView);
        statusView.setBuilder(builder2);
        getStatusView().reset();
        getStatusView().showEmpty();
        getStatusView().setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X3() {
        List list;
        Collection collection;
        C1742510vKw c1742510vKw;
        List<T> list2;
        if (this.i == 1) {
            C1742510vKw c1742510vKw2 = this.h;
            if (c1742510vKw2 != null && (collection = c1742510vKw2.mItems) != null && !collection.isEmpty() && (c1742510vKw = this.h) != null && (list2 = c1742510vKw.mItems) != 0 && list2.size() > 2) {
                this.i = 2;
                C1742510vKw c1742510vKw3 = this.h;
                if (c1742510vKw3 != null) {
                    c1742510vKw3.A = 2;
                    Iterator<InterfaceC1742710vLG> it = c1742510vKw3.D.iterator();
                    while (it.hasNext()) {
                        it.next().LLIIZ(2);
                    }
                }
                Y3().attachToRecyclerView(Z3());
                getTitleBar().getBackBtn().setVisibility(8);
                getTitleBar().getTitleView().setText(getString(R.string.__res_0x7f112aef));
                getTitleBar().getEndText().setText(getString(R.string.__res_0x7f112aed));
                getTitleBar().getEndText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060156));
                return;
            }
            return;
        }
        this.i = 1;
        if (this.j) {
            C1742520vKx c1742520vKxA4 = a4();
            C1742510vKw c1742510vKw4 = this.h;
            if (c1742510vKw4 != null) {
                list = c1742510vKw4.mItems;
            } else {
                list = null;
            }
            c1742520vKxA4.el1(list);
            this.j = false;
        }
        C1742510vKw c1742510vKw5 = this.h;
        if (c1742510vKw5 != null) {
            c1742510vKw5.A = 1;
            Iterator<InterfaceC1742710vLG> it2 = c1742510vKw5.D.iterator();
            while (it2.hasNext()) {
                it2.next().LLIIZ(1);
            }
        }
        Y3().attachToRecyclerView(null);
        getTitleBar().getBackBtn().setVisibility(0);
        getTitleBar().getTitleView().setText(getString(R.string.__res_0x7f112aeb));
        getTitleBar().getEndText().setText(getString(R.string.__res_0x7f112aee));
        getTitleBar().getEndText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextPrimary));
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

    /* JADX WARN: Type inference failed for: r12v0, types: [com.ss.android.ugc.aweme.emoji.store.mine.MineEmojiActivity$onCreate$4] */
    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String string2;
        String name = MineEmojiActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1742570vL2.LIZLLL("enter_mine_emoji_perf");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0f83);
        C1742520vKx c1742520vKxA4 = a4();
        c1742520vKxA4.getClass();
        c1742520vKxA4.e = this;
        if (TiktokSkinHelper.isNightMode()) {
            getTitleBar().getBackBtn().setImageResource(R.drawable.__res_0x7f0873d2);
        } else {
            getTitleBar().getBackBtn().setImageResource(R.drawable.__res_0x7f087359);
        }
        getTitleBar().getEndText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextPrimary));
        getTitleBar().getEndText().setText(getString(R.string.__res_0x7f112aee));
        getTitleBar().getTitleView().setText(getString(R.string.__res_0x7f112aeb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getTitleBar().getBackBtn(), new ACListenerS40S0100000_2(this, 1956));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getTitleBar().getEndText(), new ACListenerS71S0100000_34(this, 6));
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            string = extras.getString("conversation_id");
        } else {
            string = null;
        }
        this.d = string;
        Z3().setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.h = new C1742510vKw(this, a4(), Z3(), this.i, this.d, new InterfaceC286970B6m() { // from class: com.ss.android.ugc.aweme.emoji.store.mine.MineEmojiActivity.onCreate.4
            @Override // X.InterfaceC286970B6m
            public final void LIZ(C1742240vKV c1742240vKV) {
                Resources resources;
                Resources resources2;
                Resources resources3;
                Integer numValueOf = null;
                if (c1742240vKV != null) {
                    resources = c1742240vKV.LIZIZ;
                } else {
                    resources = null;
                }
                if (!AIEmojiModel.LIZLLL(resources)) {
                    if (c1742240vKV != null && (resources3 = c1742240vKV.LIZIZ) != null) {
                        numValueOf = Integer.valueOf(resources3.getStickerType());
                    }
                    if (!ElfEmojiDataManager.LJII(numValueOf) && c1742240vKV != null && (resources2 = c1742240vKV.LIZIZ) != null) {
                        long id = resources2.getId();
                        MineEmojiActivity mineEmojiActivity = MineEmojiActivity.this;
                        EmojiBusinessMobHelper.LIZJ(id, "store_emoji_manage", null, null, false);
                        int i = mineEmojiActivity.b;
                        String str = mineEmojiActivity.c;
                        C1742570vL2.LJ("enter_resource_detail_perf");
                        Intent intent = new Intent(mineEmojiActivity, (Class<?>) EmojiResourcesDetailActivity.class);
                        intent.putExtra("id", id);
                        intent.putExtra("call_type", i);
                        intent.putExtra("chat_type", str);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(mineEmojiActivity, intent, 1101);
                    }
                }
            }

            @Override // X.InterfaceC286970B6m
            public final void LIZIZ(final int i, final C1742240vKV c1742240vKV) {
                MineEmojiActivity mineEmojiActivity = MineEmojiActivity.this;
                final MineEmojiActivity mineEmojiActivity2 = MineEmojiActivity.this;
                mineEmojiActivity.f9699m = new EmojiBottomSheetDeleteDialog(mineEmojiActivity2, new InterfaceC1642706Oo() { // from class: com.ss.android.ugc.aweme.emoji.store.mine.MineEmojiActivity$onCreate$4$onClickDeleteEmoji$1
                    @Override // X.InterfaceC1642706Oo
                    public final void LIZ() {
                        EmojiBottomSheetDeleteDialog emojiBottomSheetDeleteDialog = mineEmojiActivity2.f9699m;
                        if (emojiBottomSheetDeleteDialog != null) {
                            emojiBottomSheetDeleteDialog.dismiss();
                        }
                    }

                    @Override // X.InterfaceC1642706Oo
                    public final void onConfirmClick() {
                        Resources resources;
                        Resources resources2;
                        C1742240vKV c1742240vKV2 = c1742240vKV;
                        if (c1742240vKV2 != null && (resources2 = c1742240vKV2.LIZIZ) != null && resources2.getStickerType() == 19) {
                            DuxToast.showText(mineEmojiActivity2, R.string.__res_0x7f112b22);
                            EmojiBottomSheetDeleteDialog emojiBottomSheetDeleteDialog = mineEmojiActivity2.f9699m;
                            if (emojiBottomSheetDeleteDialog != null) {
                                emojiBottomSheetDeleteDialog.dismiss();
                                return;
                            }
                            return;
                        }
                        C1742520vKx c1742520vKxA42 = mineEmojiActivity2.a4();
                        C1742240vKV c1742240vKV3 = c1742240vKV;
                        if (c1742240vKV3 != null) {
                            resources = c1742240vKV3.LIZIZ;
                        } else {
                            resources = null;
                        }
                        ALambdaS83S0201000_34 aLambdaS83S0201000_34 = new ALambdaS83S0201000_34(mineEmojiActivity2, c1742240vKV3, i, 1);
                        c1742520vKxA42.getClass();
                        if (resources == null) {
                            aLambdaS83S0201000_34.invoke(null);
                        } else {
                            Task.call(new ACallableS421S0100000_34(resources, 16), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS314S0200000_34(resources, aLambdaS83S0201000_34, 6), Task.UI_THREAD_EXECUTOR);
                        }
                    }
                });
                EmojiBottomSheetDeleteDialog emojiBottomSheetDeleteDialog = MineEmojiActivity.this.f9699m;
                if (emojiBottomSheetDeleteDialog != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(emojiBottomSheetDeleteDialog);
                }
            }
        });
        Z3().setAdapter(this.h);
        C1742570vL2.LIZJ("enter_mine_emoji_perf");
        this.b = getIntent().getIntExtra("call_type", 0);
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            string2 = extras2.getString("chat_type");
        } else {
            string2 = null;
        }
        this.c = string2;
        ListViewModel.bl1(a4(), this, C1742960vLf.LIZ(AFLambdaS332S0000000_34.get$arr$(79), new ALambdaS897S0100000_13(this, 138), new ALambdaS971S0100000_34(this, 2)), null, 12);
        C1742520vKx c1742520vKxA42 = a4();
        c1742520vKxA42.getClass();
        Task.call(new ACallableS421S0100000_34(c1742520vKxA42, 15), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS679S0100000_34(c1742520vKxA42, 12), Task.UI_THREAD_EXECUTOR);
        if (this.i == 2) {
            Y3().attachToRecyclerView(Z3());
        } else {
            Y3().attachToRecyclerView(null);
        }
    }

    @Override // X.InterfaceC1742640vL9
    public final void LJJIJIIJI(int i, int i2) {
        C1742510vKw c1742510vKw = this.h;
        if (c1742510vKw != null) {
            Collections.swap(c1742510vKw.mItems, i, i2);
            c1742510vKw.notifyItemMoved(i, i2);
        }
        this.j = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MineEmojiActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        Resources resources;
        List<T> list;
        List<T> list2;
        Bundle extras;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("MineEmojiActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 1101 && i2 == 0) {
            Object obj = null;
            if (intent != null && (extras = intent.getExtras()) != null) {
                obj = extras.get("key_resource");
            }
            if ((obj instanceof Resources) && (resources = (Resources) obj) != null && !resources.isAdd()) {
                C1742240vKV c1742240vKV = new C1742240vKV(3);
                c1742240vKV.LIZIZ = resources;
                C1742510vKw c1742510vKw = this.h;
                if (c1742510vKw != null && (list2 = c1742510vKw.mItems) != 0) {
                    list2.remove(c1742240vKV);
                }
                C1742510vKw c1742510vKw2 = this.h;
                if (c1742510vKw2 != null) {
                    c1742510vKw2.notifyDataSetChanged();
                }
                C1742510vKw c1742510vKw3 = this.h;
                if (c1742510vKw3 != null && (list = c1742510vKw3.mItems) != 0 && list.isEmpty()) {
                    c4();
                    X3();
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
