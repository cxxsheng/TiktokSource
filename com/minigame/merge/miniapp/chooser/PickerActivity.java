package com.minigame.merge.miniapp.chooser;

import X.C0JHA;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1782000wMd;
import X.C1782010wMe;
import X.C1782110wMo;
import X.C496360JRv;
import X.InterfaceC1782100wMn;
import android.app.LoaderManager;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListPopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.minigame.merge.miniapp.chooser.PickerActivity;
import com.minigame.merge.miniapp.entity.Folder;
import com.minigame.merge.miniapphost.entity.MediaEntity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes30.dex */
public class PickerActivity extends C0JHA implements InterfaceC1782100wMn, View.OnClickListener {
    public Intent f;
    public RecyclerView g;
    public Button h;
    public Button i;
    public Button j;
    public C1782000wMd k;
    public ListPopupWindow l;

    /* renamed from: m, reason: collision with root package name */
    public C1782110wMo f8295m;

    @Override // X.C0JHA, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        cancel();
    }

    @Override // X.AbstractActivityC494880JMd, com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener
    public final void onLanguageChange() {
        Z3();
    }

    public final void Z3() {
        final int intExtra = this.f.getIntExtra("select_mode", 101);
        BdpPool.runOnMain(new Runnable() { // from class: X.0wMl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i = intExtra;
                if (i == 101) {
                    ((TextView) this.b.findViewById(R.id.q17)).setText(this.b.getString(R.string.__res_0x7f115ab6));
                } else if (i == 100) {
                    ((TextView) this.b.findViewById(R.id.q17)).setText(this.b.getString(R.string.__res_0x7f115ab4));
                } else {
                    if (i != 102) {
                        return;
                    }
                    ((TextView) this.b.findViewById(R.id.q17)).setText(this.b.getString(R.string.__res_0x7f115ab7));
                }
            }
        });
    }

    public final void cancel() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("select_result", null);
        setResult(19901026, intent);
        finish();
    }

    @Override // X.C0JHA, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.cho3.PickerActivity", "com_minigame_merge_miniapp_chooser_PickerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.cho3.PickerActivity", "com_minigame_merge_miniapp_chooser_PickerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        int intExtra = this.f.getIntExtra("max_select_count", 40);
        Button button = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f11598f));
        sb.append("(");
        sb.append(this.k.c.size());
        sb.append("/");
        sb.append(intExtra);
        sb.append(")");
        button.setText(StringBuilderCache.release(sb));
        Button button2 = this.j;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getString(R.string.__res_0x7f115a6e));
        sb2.append("(");
        sb2.append(this.k.c.size());
        sb2.append(")");
        button2.setText(StringBuilderCache.release(sb2));
    }

    public final void done(ArrayList<MediaEntity> arrayList) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("select_result", arrayList);
        setResult(19901026, intent);
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            W3(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            W3(this, view);
        }
    }

    public final void X3(ArrayList<Folder> arrayList) {
        C1782000wMd c1782000wMd = this.k;
        c1782000wMd.a = arrayList.get(0).c;
        c1782000wMd.notifyDataSetChanged();
        Y3();
        this.k.h = new C1782010wMe(this);
        this.i.setText(arrayList.get(0).a);
        C1782110wMo c1782110wMo = this.f8295m;
        c1782110wMo.a = arrayList;
        c1782110wMo.notifyDataSetChanged();
    }

    public void com_minigame_merge_miniapp_chooser_PickerActivity__onClick$___twin___(View view) {
        int id = view.getId();
        if (id == R.id.q2a) {
            cancel();
            return;
        }
        if (id == R.id.q2c) {
            if (this.l.isShowing()) {
                this.l.dismiss();
                return;
            } else {
                this.l.show();
                return;
            }
        }
        if (id == R.id.q2t) {
            done(this.k.c);
            return;
        }
        if (id != R.id.q6c) {
            return;
        }
        if (this.k.c.size() <= 0) {
            ToastManager.getGlobalInstance().showToast(this, getString(R.string.__res_0x7f115ab5), 0L);
            return;
        }
        Intent intent = new Intent(this, (Class<?>) PreviewActivity.class);
        intent.putExtra("max_select_count", this.f.getIntExtra("max_select_count", 40));
        intent.putExtra("pre_raw_List", this.k.c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent, 8);
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.f = getIntent();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2596);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.q6f);
        this.g = recyclerView;
        recyclerView.setRecyclerListener(new RecyclerView.RecyclerListener() { // from class: X.0wMi
            @Override // androidx.recyclerview.widget.RecyclerView.RecyclerListener
            public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
                if (viewHolder instanceof C1781750wME) {
                    ((C1781750wME) viewHolder).a.setTag(R.id.nsg, null);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q2a), this);
        Z3();
        this.h = (Button) findViewById(R.id.q2t);
        this.i = (Button) findViewById(R.id.q2c);
        this.j = (Button) findViewById(R.id.q6c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, this);
        this.g.setLayoutManager(new GridLayoutManager(this, 3));
        this.g.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BLk
            public final int b = 3;
            public final int a = 4;

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                int i = this.a;
                rect.left = i;
                rect.bottom = i;
                if (recyclerView2.getChildLayoutPosition(view) % this.b == 0) {
                    rect.left = 0;
                }
            }
        });
        this.g.setHasFixedSize(true);
        C1782000wMd c1782000wMd = new C1782000wMd(this.f.getIntExtra("camerType", 0), new ArrayList(), this, this.f.getParcelableArrayListExtra("default_list"), this.f.getIntExtra("max_select_count", 40), this.f.getLongExtra("max_select_size", 188743680L));
        this.k = c1782000wMd;
        this.g.setAdapter(c1782000wMd);
        this.f8295m = new C1782110wMo(new ArrayList(), this);
        ListPopupWindow listPopupWindow = new ListPopupWindow(this);
        this.l = listPopupWindow;
        listPopupWindow.setBackgroundDrawable(new ColorDrawable(-1));
        this.l.setAdapter(this.f8295m);
        this.l.setHeight((int) (C496360JRv.LJFF(this) * 0.6d));
        this.l.setAnchorView(findViewById(R.id.q22));
        this.l.setModal(true);
        this.l.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: X.0wMk
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                C1782110wMo c1782110wMo = this.a.f8295m;
                if (c1782110wMo.d != i) {
                    c1782110wMo.d = i;
                    c1782110wMo.notifyDataSetChanged();
                }
                PickerActivity pickerActivity = this.a;
                pickerActivity.i.setText(pickerActivity.f8295m.a.get(i).a);
                PickerActivity pickerActivity2 = this.a;
                C1782000wMd c1782000wMd2 = pickerActivity2.k;
                C1782110wMo c1782110wMo2 = pickerActivity2.f8295m;
                c1782000wMd2.a = c1782110wMo2.a.get(c1782110wMo2.d).c;
                c1782000wMd2.notifyDataSetChanged();
                this.a.l.dismiss();
            }
        });
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && BdpBaseApp.getApplication().getApplicationInfo().targetSdkVersion >= 33) {
            if (i >= 34) {
                linkedHashSet.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            }
            switch (this.f.getIntExtra("select_mode", 101)) {
                case 100:
                    linkedHashSet.add("android.permission.READ_MEDIA_IMAGES");
                    break;
                case 101:
                    linkedHashSet.add("android.permission.READ_MEDIA_VIDEO");
                    linkedHashSet.add("android.permission.READ_MEDIA_IMAGES");
                    linkedHashSet.add("android.permission.READ_MEDIA_AUDIO");
                    break;
                case 102:
                    linkedHashSet.add("android.permission.READ_MEDIA_VIDEO");
                    break;
            }
        } else {
            linkedHashSet.add("android.permission.READ_EXTERNAL_STORAGE");
        }
        ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(this, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.c_s.chooser"), linkedHashSet, new AbsPermitListener() { // from class: X.0wMr
            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public final void onDenied(List<PermitResult> list) {
            }

            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public final void onGranted() {
                int intExtra = this.LIZ.f.getIntExtra("select_mode", 101);
                if (intExtra == 101) {
                    LoaderManager loaderManager = this.LIZ.getLoaderManager();
                    PickerActivity pickerActivity = this.LIZ;
                    loaderManager.initLoader(intExtra, null, new C1782310wN8(pickerActivity, pickerActivity));
                } else if (intExtra == 100) {
                    LoaderManager loaderManager2 = this.LIZ.getLoaderManager();
                    PickerActivity pickerActivity2 = this.LIZ;
                    loaderManager2.initLoader(intExtra, null, new C1782330wNA(pickerActivity2, pickerActivity2));
                } else {
                    if (intExtra != 102) {
                        return;
                    }
                    LoaderManager loaderManager3 = this.LIZ.getLoaderManager();
                    PickerActivity pickerActivity3 = this.LIZ;
                    loaderManager3.initLoader(intExtra, null, new C1782320wN9(pickerActivity3, pickerActivity3));
                }
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void W3(PickerActivity pickerActivity, View view) {
        String simpleName;
        pickerActivity.com_minigame_merge_miniapp_chooser_PickerActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(pickerActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.cho3.PickerActivity", "com_minigame_merge_miniapp_chooser_PickerActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    @Override // X.C0JHA, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r14, int r15, android.content.Intent r16) {
        /*
            r13 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "activity"
            boolean r2 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r13, r1, r0)
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil r0 = com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.INSTANCE
            boolean r0 = r0.isInit()
            if (r0 == 0) goto L1b
            java.lang.Class r0 = r13.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.callOnActivityResult(r0)
        L1b:
            r1 = r16
            super.onActivityResult(r14, r15, r1)
            r0 = 8
            if (r14 != r0) goto L49
            if (r1 == 0) goto L3c
            java.lang.String r0 = "select_result"
            java.util.ArrayList r1 = r1.getParcelableArrayListExtra(r0)
            r0 = 1990(0x7c6, float:2.789E-42)
            if (r15 != r0) goto L40
            X.0wMd r0 = r13.k
            if (r1 == 0) goto L36
            r0.c = r1
        L36:
            r0.notifyDataSetChanged()
            r13.Y3()
        L3c:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r2)
            return
        L40:
            r0 = 19901026(0x12faa62, float:3.2264667E-38)
            if (r15 != r0) goto L3c
            r13.done(r1)
            goto L3c
        L49:
            r0 = 9
            if (r14 == r0) goto L86
            r0 = 10
            if (r14 != r0) goto L3c
            java.lang.String r4 = X.C1781640wM3.LIZIZ
        L53:
            r0 = -1
            if (r15 != r0) goto L89
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L89
            java.io.File r1 = new java.io.File
            r1.<init>(r4)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L89
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.minigame.merge.miniapphost.entity.MediaEntity r3 = new com.minigame.merge.miniapphost.entity.MediaEntity
            java.lang.String r5 = r1.getName()
            r6 = 0
            r8 = 0
            long r9 = r1.length()
            java.lang.String r12 = ""
            r11 = r8
            r3.<init>(r4, r5, r6, r8, r9, r11, r12)
            r0.add(r3)
            r13.done(r0)
            goto L3c
        L86:
            java.lang.String r4 = X.C1781640wM3.LIZ
            goto L53
        L89:
            r13.cancel()
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.chooser.PickerActivity.onActivityResult(int, int, android.content.Intent):void");
    }
}
