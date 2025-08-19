package com.bytedance.bdp.app.miniapp.se.debug.settings;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1780660wKT;
import X.C1780690wKW;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.SearchView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.util.ClipboardManagerUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShowSettingsActivity extends AppCompatActivity {
    public Map<Integer, View> a = new LinkedHashMap();
    public final List<C1780690wKW> b = new ArrayList();
    public JSONObject c = MiniAppSettingsHelper.getSettings();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 115));
    public int e;
    public MenuItem f;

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
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.deb.set1.sho93", "com_bytedance_bdp_app_miniapp_se_debug_settings_ShowSettingsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.se.deb.set1.sho93", "com_bytedance_bdp_app_miniapp_se_debug_settings_ShowSettingsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3() {
        Iterator<String> keys = this.c.keys();
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(keys, "keys");
        while (keys.hasNext()) {
            String key = keys.next();
            Intrinsics.checkNotNullExpressionValue(key, "key");
            arrayList.add(key);
        }
        CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object objOpt = this.c.opt(str);
            if (objOpt != null) {
                ((ArrayList) this.b).add(new C1780690wKW(str, objOpt));
            }
        }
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        menu.add(0, 999, 0, "copy full Settings");
        menu.add(0, 998, 0, "switch to Bdp Settings");
        MenuItem menuItemFindItem = menu.findItem(998);
        Intrinsics.checkNotNullExpressionValue(menuItemFindItem, "menu.findItem(SWITCH_SETTINGS_SOURCE_ITEM_ID)");
        this.f = menuItemFindItem;
        return super.onCreateOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String name = ShowSettingsActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24bf);
        if (this.e == 1) {
            str = "Bdp Settings";
        } else if (UnisusIniter.INSTANCE.enableSettings()) {
            str = "Unisus Settings";
        } else {
            str = "MiniApp Settings";
        }
        setTitle(str);
        W3();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShowSettings", "in ShowSettings activity");
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.q6_);
        ((C1780660wKT) this.d.getValue()).setData(this.b);
        recyclerView.setAdapter((RecyclerView.Adapter) this.d.getValue());
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ((SearchView) _$_findCachedViewById(R.id.q6__res_0x7f0a7192)).setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: X.0wKX
            @Override // android.widget.SearchView.OnQueryTextListener
            public final boolean onQueryTextSubmit(String str2) {
                return false;
            }

            @Override // android.widget.SearchView.OnQueryTextListener
            public final boolean onQueryTextChange(String str2) {
                if (str2 == null) {
                    return false;
                }
                List<C1780690wKW> list = this.LIZ.b;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) ((C1780690wKW) next).LIZ, (CharSequence) str2, false, 2, (Object) null)) {
                        arrayList.add(next);
                    }
                }
                ((C1780660wKT) this.LIZ.d.getValue()).setData(arrayList);
                return true;
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId != 998) {
            if (itemId == 999) {
                try {
                    ClipboardManagerUtil.set(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.c), this);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, "Copied to clipboard", 0));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.set1.sho93", "oopt5itsel1", "java/lang/Exception", ProfileManager.VERSION);
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("ShowSettings", "copy error", e);
                    }
                }
            }
        } else {
            ((ArrayList) this.b).clear();
            int i = 1 - this.e;
            this.e = i;
            MenuItem menuItem = null;
            if (i == 0) {
                this.c = MiniAppSettingsHelper.getSettings();
                MenuItem menuItem2 = this.f;
                if (menuItem2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("switchItem");
                } else {
                    menuItem = menuItem2;
                }
                menuItem.setTitle("switch to Bdp Settings");
            } else {
                this.c = BdpInnerSettingsHelper.getMiniAppSettings();
                MenuItem menuItem3 = this.f;
                if (menuItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("switchItem");
                } else {
                    menuItem = menuItem3;
                }
                menuItem.setTitle("switch to MiniApp Settings");
            }
            if (this.e == 1) {
                str = "Bdp Settings";
            } else if (UnisusIniter.INSTANCE.enableSettings()) {
                str = "Unisus Settings";
            } else {
                str = "MiniApp Settings";
            }
            setTitle(str);
            W3();
            ((C1780660wKT) this.d.getValue()).setData(this.b);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShowSettingsActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
