package com.bytedance.minigame.merge.appbase.media.chooser;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListPopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.media.BdpFolder;
import com.bytedance.minigame.merge.appbase.media.BdpMediaEntity;
import com.bytedance.minigame.merge.appbase.media.chooser.adapter.BdpFolderAdapter;
import com.bytedance.minigame.merge.appbase.media.chooser.adapter.BdpMediaGridAdapter;
import com.bytedance.minigame.merge.appbase.media.chooser.adapter.SpacingDecoration;
import com.bytedance.minigame.merge.appbase.media.chooser.data.BdpMediaImageLoader;
import com.bytedance.minigame.merge.appbase.media.chooser.data.BdpMediaLoadCallback;
import com.bytedance.minigame.merge.appbase.media.chooser.data.BdpMediaLoader;
import com.bytedance.minigame.merge.appbase.media.chooser.data.BdpMediaVideoLoader;
import com.bytedance.minigame.merge.appbase.media.chooser.view.BdpMediaPickPreviewFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class BdpMediaPickActivity extends AppCompatActivity implements BdpMediaLoadCallback, View.OnClickListener {
    public ImageView btnBack;
    public Button btnCategory;
    public Button btnDone;
    public Button btnPreview;
    public BdpFolderAdapter folderAdapter;
    public ListPopupWindow folderPopupWindow;
    public BdpMediaGridAdapter gridAdapter;
    public int maxSelectCount;
    public long maxSelectSize;
    public RecyclerView recyclerView;

    public boolean com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onStop$___twin___() {
        super.onStop();
    }

    public void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public ArrayList<BdpMediaEntity> getSelectedMedias() {
        return this.gridAdapter.getSelectMedias();
    }

    private void cancel() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("select_result", null);
        setResult(19901026, intent);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getSupportFragmentManager().popBackStackImmediate()) {
            onPreviewDone(false, this.gridAdapter.getSelectMedias());
        } else {
            cancel();
        }
    }

    private void gotoPreview() {
        if (this.gridAdapter.getSelectMedias().size() <= 0) {
            ToastManager.getGlobalInstance().showToast(this, getString(R.string.__res_0x7f115ccc), 1500L);
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.av_, new BdpMediaPickPreviewFragment());
        fragmentTransactionBeginTransaction.addToBackStack(null);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private void setUpTitleBar() {
        TextView textView = (TextView) findViewById(R.id.aw4);
        String string = getString(R.string.__res_0x7f115ccd);
        int intExtra = getIntent().getIntExtra("select_mode", 101);
        if (intExtra != 100) {
            if (intExtra == 102) {
                string = getString(R.string.__res_0x7f115cce);
            }
        } else {
            string = getString(R.string.__res_0x7f115ccb);
        }
        textView.setText(string);
    }

    private void startLoadMediaData() {
        int intExtra = getIntent().getIntExtra("select_mode", 101);
        if (intExtra == 101) {
            getLoaderManager().initLoader(intExtra, null, new BdpMediaLoader(this, this));
        } else if (intExtra == 100) {
            getLoaderManager().initLoader(intExtra, null, new BdpMediaImageLoader(this, this));
        } else {
            if (intExtra != 102) {
                return;
            }
            getLoaderManager().initLoader(intExtra, null, new BdpMediaVideoLoader(this, this));
        }
    }

    private void setupFolderPopupWindow() {
        this.folderAdapter = new BdpFolderAdapter(new ArrayList(), this);
        ListPopupWindow listPopupWindow = new ListPopupWindow(this);
        this.folderPopupWindow = listPopupWindow;
        listPopupWindow.setBackgroundDrawable(new ColorDrawable(-1));
        this.folderPopupWindow.setAdapter(this.folderAdapter);
        this.folderPopupWindow.setHeight((int) (UIUtils.getScreenHeight(this) * 0.6d));
        this.folderPopupWindow.setAnchorView(findViewById(R.id.aw__res_0x7f0a0a39));
        this.folderPopupWindow.setModal(true);
        this.folderPopupWindow.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaPickActivity.3
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                BdpMediaPickActivity.this.folderAdapter.setSelectIndex(i);
                BdpMediaPickActivity bdpMediaPickActivity = BdpMediaPickActivity.this;
                bdpMediaPickActivity.btnCategory.setText(bdpMediaPickActivity.folderAdapter.getItem(i).name);
                BdpMediaPickActivity bdpMediaPickActivity2 = BdpMediaPickActivity.this;
                bdpMediaPickActivity2.gridAdapter.updateAdapter(bdpMediaPickActivity2.folderAdapter.getSelectMedias());
                BdpMediaPickActivity.this.folderPopupWindow.dismiss();
            }
        });
    }

    private void setupRecycleView() {
        this.recyclerView.setLayoutManager(new GridLayoutManager(this, BdpMediaPickConfig.GridSpanCount));
        this.recyclerView.addItemDecoration(new SpacingDecoration(BdpMediaPickConfig.GridSpanCount, BdpMediaPickConfig.GridSpace));
        this.recyclerView.setHasFixedSize(true);
        ArrayList arrayList = new ArrayList();
        Intent intent = getIntent();
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("default_list");
        this.maxSelectCount = intent.getIntExtra("max_select_count", 40);
        this.maxSelectSize = intent.getLongExtra("max_select_size", 2147483647L);
        BdpMediaGridAdapter bdpMediaGridAdapter = new BdpMediaGridAdapter(this, intent.getIntExtra("camera_type", 0), arrayList, parcelableArrayListExtra, this.maxSelectCount, this.maxSelectSize, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaPickActivity.2
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public void onActivityResult(int i, int i2, Intent intent2) {
                BdpMediaPickActivity.this.onActivityResult(i, i2, intent2);
            }
        });
        this.gridAdapter = bdpMediaGridAdapter;
        this.recyclerView.setAdapter(bdpMediaGridAdapter);
    }

    public void setupBtnText() {
        int intExtra = getIntent().getIntExtra("max_select_count", 40);
        Button button = this.btnDone;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f115c8e));
        sb.append("(");
        sb.append(this.gridAdapter.getSelectMedias().size());
        sb.append("/");
        sb.append(intExtra);
        sb.append(")");
        button.setText(StringBuilderCache.release(sb));
        Button button2 = this.btnPreview;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getString(R.string.__res_0x7f115cbf));
        sb2.append("(");
        sb2.append(this.gridAdapter.getSelectMedias().size());
        sb2.append(")");
        button2.setText(StringBuilderCache.release(sb2));
    }

    public void updateSelectedMedias(ArrayList<BdpMediaEntity> arrayList) {
        this.gridAdapter.updateAdapter(arrayList);
    }

    public static void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(BdpMediaPickActivity bdpMediaPickActivity) {
        com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(bdpMediaPickActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(bdpMediaPickActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.med.cho3.BdpMediaPickActivity", "com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(BdpMediaPickActivity bdpMediaPickActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(bdpMediaPickActivity);
        bdpMediaPickActivity.com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onResume$___twin___();
    }

    public static void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(BdpMediaPickActivity bdpMediaPickActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(bdpMediaPickActivity);
        bdpMediaPickActivity.com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onStart$___twin___();
    }

    private void done(ArrayList<BdpMediaEntity> arrayList) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("select_result", arrayList);
        setResult(19901026, intent);
        finish();
    }

    private void updateView(ArrayList<BdpMediaEntity> arrayList) {
        this.gridAdapter.updateAdapter(arrayList);
        this.gridAdapter.setOnItemClickListener(new BdpMediaGridAdapter.OnRecyclerViewItemClickListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaPickActivity.4
            @Override // com.bytedance.minigame.merge.appbase.media.chooser.adapter.BdpMediaGridAdapter.OnRecyclerViewItemClickListener
            public void onItemClick(View view, BdpMediaEntity bdpMediaEntity, ArrayList<BdpMediaEntity> arrayList2) {
                BdpMediaPickActivity.this.setupBtnText();
            }
        });
        setupBtnText();
    }

    @Override // com.bytedance.minigame.merge.appbase.media.chooser.data.BdpMediaLoadCallback
    public void onLoadResult(ArrayList<BdpFolder> arrayList) {
        BdpFolder bdpFolder = arrayList.get(0);
        updateView(bdpFolder.getMedias());
        this.btnCategory.setText(bdpFolder.name);
        this.folderAdapter.updateAdapter(arrayList);
    }

    public static void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(BdpMediaPickActivity bdpMediaPickActivity) {
        bdpMediaPickActivity.com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(bdpMediaPickActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.app.med.cho3.BdpMediaPickActivity", "com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onClick$___twin___(View view) {
        if (view == this.btnBack) {
            cancel();
            return;
        }
        if (view == this.btnCategory) {
            if (this.folderPopupWindow.isShowing()) {
                this.folderPopupWindow.dismiss();
                return;
            } else {
                this.folderPopupWindow.show();
                return;
            }
        }
        if (view == this.btnDone) {
            done(this.gridAdapter.getSelectMedias());
        } else {
            if (view != this.btnPreview) {
                return;
            }
            gotoPreview();
        }
    }

    public void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d255d);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ax0);
        this.recyclerView = recyclerView;
        recyclerView.setRecyclerListener(new RecyclerView.RecyclerListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaPickActivity.1
            @Override // androidx.recyclerview.widget.RecyclerView.RecyclerListener
            public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
                if (viewHolder instanceof BdpMediaGridAdapter.MyViewHolder) {
                    ((BdpMediaGridAdapter.MyViewHolder) viewHolder).media_image.setTag(R.id.ax_, null);
                }
            }
        });
        this.btnBack = (ImageView) findViewById(R.id.aw5);
        this.btnDone = (Button) findViewById(R.id.aw_);
        this.btnCategory = (Button) findViewById(R.id.aw6);
        this.btnPreview = (Button) findViewById(R.id.axz);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.btnBack, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.btnDone, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.btnCategory, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.btnPreview, this);
        setUpTitleBar();
        setupRecycleView();
        setupFolderPopupWindow();
        startLoadMediaData();
    }

    public void onPreviewDone(boolean z, ArrayList<BdpMediaEntity> arrayList) {
        if (z) {
            done(arrayList);
        } else {
            this.gridAdapter.notifyDataSetChanged();
            setupBtnText();
        }
    }

    public static void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpMediaPickActivity bdpMediaPickActivity, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMediaPickActivity, view);
        } else {
            OperateMonitor.onClick(view, bdpMediaPickActivity.getClass().getName());
            com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMediaPickActivity, view);
        }
    }

    public static void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(BdpMediaPickActivity bdpMediaPickActivity, Bundle bundle) {
        String name = bdpMediaPickActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(bdpMediaPickActivity.getSupportFragmentManager());
        }
        bdpMediaPickActivity.com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onCreate$___twin___(bundle);
    }

    public static void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpMediaPickActivity bdpMediaPickActivity, View view) {
        String simpleName;
        bdpMediaPickActivity.com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(bdpMediaPickActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.BdpMediaPickActivity", "com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(BdpMediaPickActivity bdpMediaPickActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), bdpMediaPickActivity.getClass().getName(), null);
        }
        return bdpMediaPickActivity.com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        String str;
        super.onActivityResult(i, i2, intent);
        if (i != 106) {
            if (i == 107) {
                str = BdpMediaPickConfig.currentCameraPhotoPath;
            } else {
                return;
            }
        } else {
            str = BdpMediaPickConfig.currentCameraVideoPath;
        }
        if (i2 == -1 && !TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists()) {
                ArrayList<BdpMediaEntity> arrayList = new ArrayList<>();
                arrayList.add(new BdpMediaEntity(str, file.getName(), 0L, 0, file.length(), 0, ""));
                done(arrayList);
                return;
            }
        }
        cancel();
    }

    public static void com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(BdpMediaPickActivity bdpMediaPickActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(bdpMediaPickActivity.getClass().getSimpleName());
        }
        bdpMediaPickActivity.com_bytedance_minigame_merge_appbase_media_chooser_BdpMediaPickActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
