package com.ss.android.ugc.aweme.im.sdk.group;

import X.C1254810ieK;
import X.C1E8H;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class IMCustomUiModeActivity extends BackPressOwnerActivity implements C1E8H {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, BuildConfig.VERSION_CODE));

    @Override // X.C1E8H
    public final void LJIIL() {
    }

    public abstract Pair<Mode, Scope> X3();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Mode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Mode[] $VALUES;
        public static final Mode DARK;
        public static final Mode DEFAULT;
        public static final Mode LIGHT;

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode mode = new Mode("DEFAULT", 0);
            DEFAULT = mode;
            Mode mode2 = new Mode("DARK", 1);
            DARK = mode2;
            Mode mode3 = new Mode("LIGHT", 2);
            LIGHT = mode3;
            Mode[] modeArr = {mode, mode2, mode3};
            $VALUES = modeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public Mode(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scope {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scope[] $VALUES;
        public static final Scope CONTENT_VIEW;
        public static final Scope GLOBAL;

        public static EnumEntries<Scope> getEntries() {
            return $ENTRIES;
        }

        public static Scope[] values() {
            return (Scope[]) $VALUES.clone();
        }

        static {
            Scope scope = new Scope("CONTENT_VIEW", 0);
            CONTENT_VIEW = scope;
            Scope scope2 = new Scope("GLOBAL", 1);
            GLOBAL = scope2;
            Scope[] scopeArr = {scope, scope2};
            $VALUES = scopeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scopeArr);
        }

        public static Scope valueOf(String str) {
            return (Scope) Enum.valueOf(Scope.class, str);
        }

        public Scope(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.IMCustomUiModeActivity", "com_ss_android_ugc_aweme_im_sdk_group_IMCustomUiModeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        int i;
        Resources resources = super.getResources();
        Pair<Mode, Scope> pairX3 = X3();
        Mode first = pairX3.getFirst();
        Scope second = pairX3.getSecond();
        if (first != Mode.DEFAULT && second == Scope.GLOBAL) {
            Configuration configuration = resources.getConfiguration();
            int i2 = configuration.uiMode;
            int i3 = i2 & 48;
            if (first == Mode.DARK) {
                i = 32;
            } else {
                i = 16;
            }
            if (i3 != i) {
                configuration.uiMode = i | (i2 & (-49));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration, null);
                TiktokSkinHelper.flush(resources);
                TiktokSkinHelper.flushAppCompat();
            }
        }
        Intrinsics.checkNotNullExpressionValue(resources, "apply(...)");
        return resources;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        boolean z;
        super.onResume();
        Mode first = X3().getFirst();
        if (first != Mode.DEFAULT) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            if (first == Mode.LIGHT) {
                z = true;
            } else {
                z = false;
            }
            immersionBarWith.statusBarDarkFont(z);
            immersionBarWith.init();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        Pair<Mode, Scope> pairX3 = X3();
        Mode first = pairX3.getFirst();
        Scope second = pairX3.getSecond();
        if (first != Mode.DEFAULT && second == Scope.CONTENT_VIEW) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, LayoutInflater.from((Context) this.b.getValue()).inflate(i, (ViewGroup) null));
        } else {
            super.setContentView(i);
            C1254810ieK.LIZ(this, getWindow().getDecorView());
        }
    }
}
