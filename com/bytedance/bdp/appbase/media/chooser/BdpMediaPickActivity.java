package com.bytedance.bdp.appbase.media.chooser;

import X.C0B8C;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1782170wMu;
import X.C1782190wMw;
import X.C1782230wN0;
import X.InterfaceC1782260wN3;
import android.app.LoaderManager;
import android.content.Context;
import android.content.CursorLoader;
import android.content.Intent;
import android.content.Loader;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.provider.MediaStore;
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
import com.bytedance.bdp.appbase.media.BdpFolder;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.appbase.media.chooser.BdpMediaPickActivity;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.image.BdpMediaPickConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class BdpMediaPickActivity extends AppCompatActivity implements InterfaceC1782260wN3, View.OnClickListener {
    public ImageView a;
    public Button b;
    public Button c;
    public Button d;
    public RecyclerView e;
    public C1782170wMu f;
    public ListPopupWindow g;
    public C1782190wMw h;
    public int i;
    public long j;

    public final void cancel() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("select_result", null);
        setResult(19901026, intent);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (getSupportFragmentManager().popBackStackImmediate()) {
            this.f.notifyDataSetChanged();
            setupBtnText();
        } else {
            cancel();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.app.med.cho3.BdpMediaPickActivity", "com_bytedance_bdp_appbase_media_chooser_BdpMediaPickActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.app.med.cho3.BdpMediaPickActivity", "com_bytedance_bdp_appbase_media_chooser_BdpMediaPickActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void setupBtnText() {
        int intExtra = getIntent().getIntExtra("max_select_count", 40);
        Button button = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f110c93));
        sb.append("(");
        sb.append(this.f.c.size());
        sb.append("/");
        sb.append(intExtra);
        sb.append(")");
        button.setText(StringBuilderCache.release(sb));
        Button button2 = this.d;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getString(R.string.__res_0x7f110cc5));
        sb2.append("(");
        sb2.append(this.f.c.size());
        sb2.append(")");
        button2.setText(StringBuilderCache.release(sb2));
    }

    public final void done(ArrayList<BdpMediaEntity> arrayList) {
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

    public final void onLoadResult(ArrayList<BdpFolder> arrayList) {
        BdpFolder bdpFolder = arrayList.get(0);
        ArrayList<BdpMediaEntity> arrayList2 = bdpFolder.c;
        C1782170wMu c1782170wMu = this.f;
        c1782170wMu.b = arrayList2;
        c1782170wMu.notifyDataSetChanged();
        this.f.f = new C1782230wN0(this);
        setupBtnText();
        this.c.setText(bdpFolder.a);
        C1782190wMw c1782190wMw = this.h;
        c1782190wMw.a = arrayList;
        c1782190wMw.notifyDataSetChanged();
    }

    public void com_bytedance_bdp_appbase_media_chooser_BdpMediaPickActivity__onClick$___twin___(View view) {
        if (view == this.a) {
            cancel();
            return;
        }
        if (view == this.c) {
            if (this.g.isShowing()) {
                this.g.dismiss();
                return;
            } else {
                this.g.show();
                return;
            }
        }
        if (view == this.b) {
            done(this.f.c);
            return;
        }
        if (view != this.d) {
            return;
        }
        if (this.f.c.size() <= 0) {
            ToastManager.getGlobalInstance().showToast(this, getString(R.string.__res_0x7f110ccd), 1500L);
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.av_, new C0B8C());
        fragmentTransactionBeginTransaction.addToBackStack(null);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [X.0wMs] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d057d);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ax0);
        this.e = recyclerView;
        recyclerView.setRecyclerListener(new RecyclerView.RecyclerListener() { // from class: X.0wMt
            @Override // androidx.recyclerview.widget.RecyclerView.RecyclerListener
            public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
                if (viewHolder instanceof C1782200wMx) {
                    ((C1782200wMx) viewHolder).a.setTag(R.id.ax_, null);
                }
            }
        });
        this.a = (ImageView) findViewById(R.id.aw5);
        this.b = (Button) findViewById(R.id.aw_);
        this.c = (Button) findViewById(R.id.aw6);
        this.d = (Button) findViewById(R.id.axz);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, this);
        TextView textView = (TextView) findViewById(R.id.aw4);
        String string = getString(R.string.__res_0x7f110ccf);
        int intExtra = getIntent().getIntExtra("select_mode", 101);
        if (intExtra != 100) {
            if (intExtra == 102) {
                string = getString(R.string.__res_0x7f110cd0);
            }
        } else {
            string = getString(R.string.__res_0x7f110ccc);
        }
        textView.setText(string);
        this.e.setLayoutManager(new GridLayoutManager(this, BdpMediaPickConfig.GridSpanCount));
        RecyclerView recyclerView2 = this.e;
        final int i = BdpMediaPickConfig.GridSpanCount;
        final int i2 = BdpMediaPickConfig.GridSpace;
        recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(i, i2) { // from class: X.0BLj
            public final int a;
            public final int b;

            {
                this.b = i;
                this.a = i2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView3, RecyclerView.State state) {
                int i3 = this.a;
                rect.left = i3;
                rect.bottom = i3;
                if (recyclerView3.getChildLayoutPosition(view) % this.b == 0) {
                    rect.left = 0;
                }
            }
        });
        this.e.setHasFixedSize(true);
        ArrayList arrayList = new ArrayList();
        Intent intent = getIntent();
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("default_list");
        this.i = intent.getIntExtra("max_select_count", 40);
        this.j = intent.getLongExtra("max_select_size", 2147483647L);
        C1782170wMu c1782170wMu = new C1782170wMu(this, intent.getIntExtra("camera_type", 0), arrayList, parcelableArrayListExtra, this.i, this.j, new BdpActivityResultRequest.Callback() { // from class: X.0wMs
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i3, int i4, Intent intent2) {
                this.LIZ.onActivityResult(i3, i4, intent2);
            }
        });
        this.f = c1782170wMu;
        this.e.setAdapter(c1782170wMu);
        this.h = new C1782190wMw(new ArrayList(), this);
        ListPopupWindow listPopupWindow = new ListPopupWindow(this);
        this.g = listPopupWindow;
        listPopupWindow.setBackgroundDrawable(new ColorDrawable(-1));
        this.g.setAdapter(this.h);
        this.g.setHeight((int) (UIUtils.getScreenHeight(this) * 0.6d));
        this.g.setAnchorView(findViewById(R.id.aw__res_0x7f0a0a39));
        this.g.setModal(true);
        this.g.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: X.0wMq
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i3, long j) {
                C1782190wMw c1782190wMw = this.a.h;
                if (c1782190wMw.c != i3) {
                    c1782190wMw.c = i3;
                    c1782190wMw.notifyDataSetChanged();
                }
                BdpMediaPickActivity bdpMediaPickActivity = this.a;
                bdpMediaPickActivity.c.setText(bdpMediaPickActivity.h.a.get(i3).a);
                BdpMediaPickActivity bdpMediaPickActivity2 = this.a;
                C1782170wMu c1782170wMu2 = bdpMediaPickActivity2.f;
                C1782190wMw c1782190wMw2 = bdpMediaPickActivity2.h;
                c1782170wMu2.b = c1782190wMw2.a.get(c1782190wMw2.c).c;
                c1782170wMu2.notifyDataSetChanged();
                this.a.g.dismiss();
            }
        });
        int intExtra2 = getIntent().getIntExtra("select_mode", 101);
        if (intExtra2 == 101) {
            getLoaderManager().initLoader(intExtra2, null, new LoaderManager.LoaderCallbacks(this, this) { // from class: X.0wN7
                public final String[] LIZ = {"_data", "_display_name", "date_added", "media_type", "_size", "_id", "parent"};
                public final Context LIZIZ;
                public final InterfaceC1782260wN3 LIZJ;

                @Override // android.app.LoaderManager.LoaderCallbacks
                public final void onLoaderReset(Loader loader) {
                }

                {
                    this.LIZIZ = this;
                    this.LIZJ = this;
                }

                @Override // android.app.LoaderManager.LoaderCallbacks
                public final Loader onCreateLoader(int i3, Bundle bundle2) {
                    return new CursorLoader(this.LIZIZ, MediaStore.Files.getContentUri("external"), this.LIZ, "media_type=1 OR media_type=3", null, "date_added DESC");
                }

                @Override // android.app.LoaderManager.LoaderCallbacks
                public final void onLoadFinished(Loader loader, Object obj) {
                    ArrayList<BdpFolder> arrayList2 = new ArrayList<>();
                    BdpFolder bdpFolder = new BdpFolder(this.LIZIZ.getResources().getString(R.string.__res_0x7f110c87));
                    arrayList2.add(bdpFolder);
                    BdpFolder bdpFolder2 = new BdpFolder(this.LIZIZ.getResources().getString(R.string.__res_0x7f110c89));
                    arrayList2.add(bdpFolder2);
                    Cursor cursor = (Cursor) obj;
                    if (cursor != null) {
                        while (!cursor.isClosed() && cursor.moveToNext()) {
                            String string2 = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                            String string3 = cursor.getString(cursor.getColumnIndexOrThrow("_display_name"));
                            long j = cursor.getLong(cursor.getColumnIndexOrThrow("date_added"));
                            int i3 = cursor.getInt(cursor.getColumnIndexOrThrow("media_type"));
                            long j2 = cursor.getLong(cursor.getColumnIndexOrThrow("_size"));
                            int i4 = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
                            if (j2 >= 1 && new File(string2).exists()) {
                                String strLIZ = C1782270wN4.LIZ(string2);
                                BdpMediaEntity bdpMediaEntity = new BdpMediaEntity(string2, string3, j, i3, j2, i4, strLIZ);
                                bdpFolder.LIZ(bdpMediaEntity);
                                if (i3 == 3) {
                                    bdpFolder2.LIZ(bdpMediaEntity);
                                }
                                int iLIZIZ = C1782270wN4.LIZIZ(arrayList2, strLIZ);
                                if (iLIZIZ != -1) {
                                    arrayList2.get(iLIZIZ).LIZ(bdpMediaEntity);
                                } else {
                                    BdpFolder bdpFolder3 = new BdpFolder(strLIZ);
                                    bdpFolder3.LIZ(bdpMediaEntity);
                                    arrayList2.add(bdpFolder3);
                                }
                            }
                        }
                        cursor.close();
                    }
                    ((BdpMediaPickActivity) this.LIZJ).onLoadResult(arrayList2);
                }
            });
        } else if (intExtra2 == 100) {
            getLoaderManager().initLoader(intExtra2, null, new LoaderManager.LoaderCallbacks(this, this) { // from class: X.0wN5
                public final String[] LIZ = {"_data", "_display_name", "date_added", "mime_type", "_size", "_id"};
                public final Context LIZIZ;
                public final InterfaceC1782260wN3 LIZJ;

                @Override // android.app.LoaderManager.LoaderCallbacks
                public final void onLoaderReset(Loader loader) {
                }

                @Override // android.app.LoaderManager.LoaderCallbacks
                public final Loader onCreateLoader(int i3, Bundle bundle2) {
                    return new CursorLoader(this.LIZIZ, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this.LIZ, null, null, "date_added DESC");
                }

                {
                    this.LIZIZ = this;
                    this.LIZJ = this;
                }

                @Override // android.app.LoaderManager.LoaderCallbacks
                public final void onLoadFinished(Loader loader, Object obj) {
                    ArrayList<BdpFolder> arrayList2 = new ArrayList<>();
                    BdpFolder bdpFolder = new BdpFolder(this.LIZIZ.getResources().getString(R.string.__res_0x7f110c88));
                    arrayList2.add(bdpFolder);
                    Cursor cursor = (Cursor) obj;
                    if (cursor != null) {
                        while (!cursor.isClosed() && cursor.moveToNext()) {
                            String string2 = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                            String string3 = cursor.getString(cursor.getColumnIndexOrThrow("_display_name"));
                            long j = cursor.getLong(cursor.getColumnIndexOrThrow("date_added"));
                            int i3 = cursor.getInt(cursor.getColumnIndexOrThrow("mime_type"));
                            long j2 = cursor.getLong(cursor.getColumnIndexOrThrow("_size"));
                            int i4 = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
                            if (j2 >= 1 && new File(string2).exists()) {
                                String strLIZ = C1782270wN4.LIZ(string2);
                                BdpMediaEntity bdpMediaEntity = new BdpMediaEntity(string2, string3, j, i3, j2, i4, strLIZ);
                                bdpFolder.LIZ(bdpMediaEntity);
                                int iLIZIZ = C1782270wN4.LIZIZ(arrayList2, strLIZ);
                                if (iLIZIZ != -1) {
                                    arrayList2.get(iLIZIZ).LIZ(bdpMediaEntity);
                                } else {
                                    BdpFolder bdpFolder2 = new BdpFolder(strLIZ);
                                    bdpFolder2.LIZ(bdpMediaEntity);
                                    arrayList2.add(bdpFolder2);
                                }
                            }
                        }
                        cursor.close();
                    }
                    ((BdpMediaPickActivity) this.LIZJ).onLoadResult(arrayList2);
                }
            });
        } else {
            if (intExtra2 != 102) {
                return;
            }
            getLoaderManager().initLoader(intExtra2, null, new LoaderManager.LoaderCallbacks(this, this) { // from class: X.0wN6
                public final String[] LIZ = {"_data", "_display_name", "date_added", "media_type", "_size", "_id", "duration", "parent"};
                public final Context LIZIZ;
                public final InterfaceC1782260wN3 LIZJ;

                @Override // android.app.LoaderManager.LoaderCallbacks
                public final void onLoaderReset(Loader loader) {
                }

                {
                    this.LIZIZ = this;
                    this.LIZJ = this;
                }

                @Override // android.app.LoaderManager.LoaderCallbacks
                public final Loader onCreateLoader(int i3, Bundle bundle2) {
                    return new CursorLoader(this.LIZIZ, MediaStore.Files.getContentUri("external"), this.LIZ, "media_type=3", null, "date_added DESC");
                }

                @Override // android.app.LoaderManager.LoaderCallbacks
                public final void onLoadFinished(Loader loader, Object obj) {
                    ArrayList<BdpFolder> arrayList2 = new ArrayList<>();
                    BdpFolder bdpFolder = new BdpFolder(this.LIZIZ.getResources().getString(R.string.__res_0x7f110c89));
                    arrayList2.add(bdpFolder);
                    Cursor cursor = (Cursor) obj;
                    if (cursor != null) {
                        while (!cursor.isClosed() && cursor.moveToNext()) {
                            String string2 = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                            String string3 = cursor.getString(cursor.getColumnIndexOrThrow("_display_name"));
                            long j = cursor.getLong(cursor.getColumnIndexOrThrow("date_added"));
                            int i3 = cursor.getInt(cursor.getColumnIndexOrThrow("media_type"));
                            long j2 = cursor.getLong(cursor.getColumnIndexOrThrow("_size"));
                            int i4 = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
                            long j3 = cursor.getLong(cursor.getColumnIndexOrThrow("duration"));
                            if (j2 >= 1 && new File(string2).exists()) {
                                String strLIZ = C1782270wN4.LIZ(string2);
                                BdpMediaEntity bdpMediaEntity = new BdpMediaEntity(string2, string3, j, i3, j2, i4, strLIZ);
                                bdpMediaEntity.a = j3;
                                bdpFolder.LIZ(bdpMediaEntity);
                                int iLIZIZ = C1782270wN4.LIZIZ(arrayList2, strLIZ);
                                if (iLIZIZ != -1) {
                                    arrayList2.get(iLIZIZ).LIZ(bdpMediaEntity);
                                } else {
                                    BdpFolder bdpFolder2 = new BdpFolder(strLIZ);
                                    bdpFolder2.LIZ(bdpMediaEntity);
                                    arrayList2.add(bdpFolder2);
                                }
                            }
                        }
                        cursor.close();
                    }
                    ((BdpMediaPickActivity) this.LIZJ).onLoadResult(arrayList2);
                }
            });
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

    public static void W3(BdpMediaPickActivity bdpMediaPickActivity, View view) {
        String simpleName;
        bdpMediaPickActivity.com_bytedance_bdp_appbase_media_chooser_BdpMediaPickActivity__onClick$___twin___(view);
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.med.cho3.BdpMediaPickActivity", "com_bytedance_bdp_appbase_media_chooser_BdpMediaPickActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r10, int r11, android.content.Intent r12) {
        /*
            r9 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "activity"
            boolean r2 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r9, r1, r0)
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil r0 = com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.INSTANCE
            boolean r0 = r0.isInit()
            if (r0 == 0) goto L1b
            java.lang.Class r0 = r9.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.callOnActivityResult(r0)
        L1b:
            super.onActivityResult(r10, r11, r12)
            r0 = 106(0x6a, float:1.49E-43)
            if (r10 == r0) goto L5d
            r0 = 107(0x6b, float:1.5E-43)
            if (r10 != r0) goto L55
            java.lang.String r4 = com.bytedance.bdp.serviceapi.defaults.image.BdpMediaPickConfig.currentCameraPhotoPath
        L28:
            r0 = -1
            if (r11 != r0) goto L59
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L59
            java.io.File r1 = new java.io.File
            r1.<init>(r4)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L59
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.bytedance.bdp.appbase.media.BdpMediaEntity r3 = new com.bytedance.bdp.appbase.media.BdpMediaEntity
            java.lang.String r5 = r1.getName()
            long r6 = r1.length()
            r8 = 3
            r3.<init>(r4, r5, r6, r8)
            r0.add(r3)
            r9.done(r0)
        L55:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r2)
            return
        L59:
            r9.cancel()
            goto L55
        L5d:
            java.lang.String r4 = com.bytedance.bdp.serviceapi.defaults.image.BdpMediaPickConfig.currentCameraVideoPath
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.media.chooser.BdpMediaPickActivity.onActivityResult(int, int, android.content.Intent):void");
    }
}
