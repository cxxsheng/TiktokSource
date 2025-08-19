package com.ss.android.ugc.aweme.services.external.pixelplastic;

import android.app.Activity;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IPixelPlasticService {
    void fetchPixelPlasticModel(List<String> list, boolean z, HashMap<String, Object> map, IEffectPlatformBaseListener<Object> iEffectPlatformBaseListener);

    void fetchPixelPlasticModelWithCache(List<String> list, boolean z, HashMap<String, Object> map, IEffectPlatformBaseListener<Object> iEffectPlatformBaseListener);

    String getFeatureBits();

    boolean imageAlbumNoteEditUsePixelTemplate();

    void launchToAlbum(Activity activity, String str, boolean z, PixelPlasticContextModel pixelPlasticContextModel, HashMap<String, Object> map, boolean z2, int i, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3);

    boolean launchToAlbum(Activity activity, Object obj, boolean z, PixelPlasticContextModel pixelPlasticContextModel, HashMap<String, Object> map, Map<String, ? extends Object> map2);

    public static final class DefaultImpls {
        public static /* synthetic */ boolean launchToAlbum$default(IPixelPlasticService iPixelPlasticService, Activity activity, Object obj, boolean z, PixelPlasticContextModel pixelPlasticContextModel, HashMap map, Map map2, int i, Object obj2) {
            HashMap map3 = map;
            if (obj2 == null) {
                Map map4 = null;
                if ((i & 16) != 0) {
                    map3 = null;
                }
                if ((i & 32) == 0) {
                    map4 = map2;
                }
                return iPixelPlasticService.launchToAlbum(activity, obj, z, pixelPlasticContextModel, map3, map4);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchToAlbum");
        }

        public static /* synthetic */ void launchToAlbum$default(IPixelPlasticService iPixelPlasticService, Activity activity, String str, boolean z, PixelPlasticContextModel pixelPlasticContextModel, HashMap map, boolean z2, int i, Map map2, Map map3, int i2, Object obj) {
            Map map4 = map2;
            int i3 = i;
            boolean z3 = z2;
            HashMap map5 = map;
            if (obj == null) {
                Map map6 = null;
                if ((i2 & 16) != 0) {
                    map5 = null;
                }
                if ((i2 & 32) != 0) {
                    z3 = false;
                }
                if ((i2 & 64) != 0) {
                    i3 = 4;
                }
                if ((i2 & 128) != 0) {
                    map4 = null;
                }
                if ((i2 & 256) == 0) {
                    map6 = map3;
                }
                iPixelPlasticService.launchToAlbum(activity, str, z, pixelPlasticContextModel, map5, z3, i3, map4, map6);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchToAlbum");
        }
    }
}
