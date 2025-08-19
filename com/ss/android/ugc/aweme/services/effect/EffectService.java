package com.ss.android.ugc.aweme.services.effect;

import X.C0GU1;
import X.C0RRR;
import X.C2268221DjV;
import X.C2316521FfD;
import X.C2317371Fga;
import X.InterfaceC1829320xax;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class EffectService implements IEffectService {
    public static EffectService sInstance;
    public PoiEffectCheckHelper poiEffectCheckHelper = new PoiEffectCheckHelper();
    public File MV_RES_CACHE_FILE = new File(C2317371Fga.LJJIII.LJLJL().LIZJ().LIZLLL());

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public String getLiveStickerPannel() {
        return "livestreaming";
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public String getCacheDir() {
        return C2316521FfD.c.getAbsolutePath();
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public ArrayList<String> getDraftEffectList() {
        return C2316521FfD.LJJLIIIJLJLI();
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public String getModelCacheDir() {
        return C2316521FfD.d.getAbsolutePath();
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public Map<String, String> getPoiLastMap() {
        return this.poiEffectCheckHelper.getPoiLastMap();
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public void setPoiLastSP() {
        this.poiEffectCheckHelper.setPoiLastSP();
    }

    public static EffectService getInstance() {
        if (sInstance == null) {
            synchronized (EffectService.class) {
                if (sInstance == null) {
                    sInstance = new EffectService();
                }
            }
        }
        return sInstance;
    }

    private InterfaceC1829320xax getStickerFetch(C0GU1 c0gu1) {
        return C0RRR.LIZ(c0gu1);
    }

    private /* synthetic */ Unit lambda$createMvEffectPlatform$2(EffectPlatformBuilder effectPlatformBuilder) {
        effectPlatformBuilder.setCacheDir(this.MV_RES_CACHE_FILE);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit lambda$createFontEffectPlatform$3(EffectPlatformBuilder effectPlatformBuilder) {
        effectPlatformBuilder.setCacheDir(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()), "font"));
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public C0GU1 createFontEffectPlatform(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IEffectPlatformFactory iEffectPlatformFactoryLIZ = EffectPlatformFactory.LIZ();
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(context);
        lambda$createFontEffectPlatform$3(effectPlatformBuilder);
        return iEffectPlatformFactoryLIZ.create(effectPlatformBuilder, true);
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public C0GU1 createMvEffectPlatform(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IEffectPlatformFactory iEffectPlatformFactoryLIZ = EffectPlatformFactory.LIZ();
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(context);
        lambda$createMvEffectPlatform$2(effectPlatformBuilder);
        return iEffectPlatformFactoryLIZ.create(effectPlatformBuilder, true);
    }

    public static /* synthetic */ Unit lambda$createEffectPlatform$0(String str, EffectPlatformBuilder effectPlatformBuilder) {
        effectPlatformBuilder.setRegion(str);
        return Unit.INSTANCE;
    }

    private /* synthetic */ Unit lambda$createMvEffectPlatform$1(String str, EffectPlatformBuilder effectPlatformBuilder) {
        effectPlatformBuilder.setRegion(str);
        effectPlatformBuilder.setCacheDir(this.MV_RES_CACHE_FILE);
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public C0GU1 createEffectPlatform(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        IEffectPlatformFactory iEffectPlatformFactoryLIZ = EffectPlatformFactory.LIZ();
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(context);
        lambda$createEffectPlatform$0(str, effectPlatformBuilder);
        return iEffectPlatformFactoryLIZ.create(effectPlatformBuilder, true);
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public C0GU1 createMvEffectPlatform(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        IEffectPlatformFactory iEffectPlatformFactoryLIZ = EffectPlatformFactory.LIZ();
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(context);
        lambda$createMvEffectPlatform$1(str, effectPlatformBuilder);
        return iEffectPlatformFactoryLIZ.create(effectPlatformBuilder, true);
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public void downloadEffectWithMusicBind(Effect effect, C0GU1 c0gu1, IFetchEffectListener iFetchEffectListener) {
        getStickerFetch(c0gu1).LJIIL(effect, iFetchEffectListener);
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public void fetchEffectWithMusicBind(C0GU1 c0gu1, String str, String str2, IFetchEffectListener iFetchEffectListener) {
        getStickerFetch(c0gu1).fetchEffect(str, str2, iFetchEffectListener);
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService
    public void fetchEffectWithMusicBind(C0GU1 c0gu1, String str, Map<String, String> map, IFetchEffectListener iFetchEffectListener) {
        getStickerFetch(c0gu1).LJIIJJI(str, map, iFetchEffectListener);
    }
}
