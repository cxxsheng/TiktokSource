package com.ss.android.ugc.aweme.homepage.experiment;

import X.C14FI;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageBottomSkinSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("homepage_bottom_change_skin")
/* loaded from: classes36.dex */
public final class HomepageBottomSkinSettings {
    public static Drawable LIZIZ;
    public static Drawable LIZJ;
    public static boolean LIZLLL;
    public static boolean LJFF;
    public static final HomepageBottomSkinSettings LIZ = new HomepageBottomSkinSettings();
    public static final List<C14FI> LJ = new ArrayList();

    @Group(isDefault = true, value = "默认配置")
    public static final HomepageBottomSkinConfig LJI = new HomepageBottomSkinConfig(false, null, null, null, null, null, null, true);
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy((HomepageBottomSkinSettings$config$2) new Function0<HomepageBottomSkinConfig>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.HomepageBottomSkinSettings$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HomepageBottomSkinConfig invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            HomepageBottomSkinConfig homepageBottomSkinConfig = HomepageBottomSkinSettings.LJI;
            HomepageBottomSkinConfig homepageBottomSkinConfig2 = (HomepageBottomSkinConfig) settingsManager.getValueSafely("homepage_bottom_change_skin", HomepageBottomSkinConfig.class, homepageBottomSkinConfig);
            if (homepageBottomSkinConfig2 == null) {
                HomepageBottomSkinSettings.LIZ.getClass();
                return homepageBottomSkinConfig;
            }
            return homepageBottomSkinConfig2;
        }
    });

    public static void LIZIZ(boolean z) {
        String str;
        if (LIZLLL) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_skin_switch", linkedHashMap, "com.ss.android.ugc.aweme.homepage.experiment.HomepageBottomSkinSettings", "com.ss.android.ugc.aweme.homepage.experiment.HomepageBottomSkinSettings", "monitor", "(Z)V", "0");
        LIZLLL = true;
    }

    public static void LIZJ(C14FI listener) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Drawable drawable2 = LIZIZ;
        if (drawable2 != null && (drawable = LIZJ) != null) {
            listener.LIZ(drawable2, drawable, null, null);
            return;
        }
        ArrayList arrayList = (ArrayList) LJ;
        arrayList.add(listener);
        Lazy lazy = LJII;
        if (!((HomepageBottomSkinConfig) lazy.getValue()).isValid()) {
            ALog.i("HomePageBottomSkin", "loadDrawables >>> config is not valid.");
            new Throwable("config is not valid.");
            listener.onFailed();
            arrayList.clear();
            return;
        }
        if (LJFF) {
            return;
        }
        LJFF = true;
        LIZ(((HomepageBottomSkinConfig) lazy.getValue()).getLightImages(), true);
        LIZ(((HomepageBottomSkinConfig) lazy.getValue()).getNightImages(), false);
    }

    public static void LIZ(final List list, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadDrawables >>> isLight:");
        sb.append(z);
        sb.append(", url : ");
        sb.append(list);
        ALog.i("HomePageBottomSkin", StringBuilderCache.release(sb));
        final HashMap map = new HashMap();
        if (list != null) {
            final int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final String str = (String) obj;
                Lighten.load(str).loadBitmap(new DummyImageLoadListener() { // from class: X.14FH
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("url load failed:");
                        sb2.append(str);
                        sb2.append(", isLight: ");
                        sb2.append(z);
                        ALog.e("HomePageBottomSkin", StringBuilderCache.release(sb2));
                        ((ArrayList) HomepageBottomSkinSettings.LJ).clear();
                        HomepageBottomSkinSettings.LIZ.getClass();
                        HomepageBottomSkinSettings.LIZIZ(false);
                        HomepageBottomSkinSettings.LJFF = false;
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        if (bitmap != null) {
                            map.put(Integer.valueOf(i), new C1675120taF(bitmap));
                            HomepageBottomSkinSettings homepageBottomSkinSettings = HomepageBottomSkinSettings.LIZ;
                            HashMap<Integer, Drawable> map2 = map;
                            int size = list.size();
                            boolean z2 = z;
                            homepageBottomSkinSettings.getClass();
                            if (map2.size() == size) {
                                int size2 = map2.size();
                                Drawable[] drawableArr = new Drawable[size2];
                                for (int i3 = 0; i3 < size2; i3++) {
                                    drawableArr[i3] = map2.get(Integer.valueOf(i3));
                                }
                                LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
                                if (z2) {
                                    HomepageBottomSkinSettings.LIZIZ = layerDrawable;
                                } else {
                                    HomepageBottomSkinSettings.LIZJ = layerDrawable;
                                }
                                if (HomepageBottomSkinSettings.LIZIZ != null && HomepageBottomSkinSettings.LIZJ != null) {
                                    Iterator it = ((ArrayList) HomepageBottomSkinSettings.LJ).iterator();
                                    while (it.hasNext()) {
                                        ((C14FI) it.next()).LIZ(HomepageBottomSkinSettings.LIZIZ, HomepageBottomSkinSettings.LIZJ, null, null);
                                    }
                                    HomepageBottomSkinSettings.LIZIZ(true);
                                    HomepageBottomSkinSettings.LIZIZ = null;
                                    HomepageBottomSkinSettings.LIZJ = null;
                                    ((ArrayList) HomepageBottomSkinSettings.LJ).clear();
                                    HomepageBottomSkinSettings.LJFF = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        ((ArrayList) HomepageBottomSkinSettings.LJ).clear();
                    }
                });
                i = i2;
            }
            return;
        }
        ((ArrayList) LJ).clear();
    }
}
