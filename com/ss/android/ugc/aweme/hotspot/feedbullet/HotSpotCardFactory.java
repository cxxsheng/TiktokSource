package com.ss.android.ugc.aweme.hotspot.feedbullet;

import X.C08WW;
import X.C1677140tdV;
import X.C1677160tdX;
import X.C1677340tdp;
import X.C1E7Q;
import X.C21620319cc;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import X.InterfaceC1677110tdS;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes28.dex */
public final class HotSpotCardFactory implements IBulletHolderProviderFactory {
    public static HotSpotCardFactory LJIILLIIL() {
        return new HotSpotCardFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Map LIZIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int LIZJ(Aweme aweme) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJII() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJIIIIZZ(Aweme aweme) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final HunterCachePool LJIIIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJIIL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Bundle LJIILL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int getAwemeType() {
        return 116;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1653600t1X getCallback() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void getScene() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final C1677340tdp LIZ() {
        return C1677340tdp.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1677110tdS LJIILIIL() {
        return new C1677160tdX();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Boolean LJI(HunterContext hunterContext, HunterContext hunterContext2) {
        C1677140tdV.LIZ(hunterContext, hunterContext2);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LIZLLL(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        BulletHolderManager.LIZ.getClass();
        return BulletHolderManager.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Map LJIIJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = HotSpotUtils.LIZ;
        linkedHashMap.put("has_hot_channel", Boolean.valueOf(C1E7Q.LIZIZ.LIZJ("homepage_pad_hot")));
        FeedFontMode feedFontModeLIZIZ = C21620319cc.LIZIZ.LIZIZ();
        int i = C08WW.LIZ[feedFontModeLIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            linkedHashMap.put("enable_font_scale", ProfileManager.VERSION);
            linkedHashMap.put("font_scale", String.valueOf(FeedFontMode.SCALE_115.getValue()));
            linkedHashMap.put("native_font_scale", String.valueOf(feedFontModeLIZIZ.getValue()));
        }
        return linkedHashMap;
    }
}
