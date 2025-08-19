package com.ss.android.ugc.aweme.plugin.xground.ground;

import X.C1313980kBl;
import X.C19766512Fg;
import X.C20049013Px;
import X.InterfaceC1314000kBn;
import X.InterfaceC1314020kBp;
import X.InterfaceC1333850kho;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameEntranceStruct;
import com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameStruct;
import com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class XGroundServiceImpl implements XGroundService, InterfaceC1333850kho {
    public static final Set<String> LIZIZ;
    public InterfaceC1314020kBp LIZ;

    public static XGroundServiceImpl LJ() {
        return new XGroundServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
    public final void onStart() {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
    public final void onStop() {
    }

    static {
        new Object() { // from class: X.0kBq
        };
        LIZIZ = new LinkedHashSet();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
    public final void LIZ() {
        InterfaceC1314020kBp interfaceC1314020kBp = this.LIZ;
        if (interfaceC1314020kBp != null) {
            interfaceC1314020kBp.unbind();
            interfaceC1314020kBp.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
    public final void LIZJ() {
        InterfaceC1314020kBp interfaceC1314020kBp = this.LIZ;
        if (interfaceC1314020kBp != null) {
            interfaceC1314020kBp.bind();
            interfaceC1314020kBp.onPageSelected();
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
    public final void unbind() {
        InterfaceC1314020kBp interfaceC1314020kBp = this.LIZ;
        if (interfaceC1314020kBp != null) {
            interfaceC1314020kBp.unbind();
        }
        InterfaceC1314020kBp interfaceC1314020kBp2 = this.LIZ;
        if (interfaceC1314020kBp2 != null) {
            interfaceC1314020kBp2.LIZJ();
        }
        this.LIZ = null;
    }

    @Override // X.InterfaceC1333850kho
    public final void LIZIZ(boolean z) {
        InterfaceC1314020kBp interfaceC1314020kBp = this.LIZ;
        if (interfaceC1314020kBp != null) {
            interfaceC1314020kBp.LIZIZ(z);
        }
    }

    public static boolean LJFF(Aweme aweme) {
        String cloudGameId;
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                cloudGameId = awemeRawAdLIZIZ.getCloudGameId();
            } else {
                cloudGameId = null;
            }
            if (!TextUtils.isEmpty(cloudGameId)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
    public final void LIZLLL(Aweme aweme, InterfaceC1314000kBn entranceHost) {
        CloudGameEntranceStruct entranceStruct;
        boolean z;
        boolean z2;
        String jSONString;
        String jSONString2;
        CloudGameEntranceStruct entranceStruct2;
        String cloudGameId;
        Long adId;
        Long creativeId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(entranceHost, "entranceHost");
        InterfaceC1314020kBp xGroundEntrance = null;
        CloudGameStruct cloudGame = aweme.getCloudGame();
        if (cloudGame != null) {
            entranceStruct = cloudGame.getEntranceStruct();
        } else {
            entranceStruct = null;
        }
        if (entranceStruct == null && !LJFF(aweme)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not valid aweme, ");
            sb.append(aweme.getDesc());
            ALog.i("XGroundServiceImpl", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("entranceStruct:");
            CloudGameStruct cloudGame2 = aweme.getCloudGame();
            if (cloudGame2 != null) {
                entranceStruct2 = cloudGame2.getEntranceStruct();
            } else {
                entranceStruct2 = null;
            }
            sb2.append(entranceStruct2);
            ALog.i("XGroundServiceImpl", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isAd:");
            sb3.append(Boolean.valueOf(aweme.isAd()));
            ALog.i("XGroundServiceImpl", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("cloudGameId:");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                cloudGameId = awemeRawAdLIZIZ.getCloudGameId();
            } else {
                cloudGameId = null;
            }
            sb4.append(cloudGameId);
            ALog.i("XGroundServiceImpl", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("adId:");
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                adId = awemeRawAdLIZIZ2.getAdId();
            } else {
                adId = null;
            }
            sb5.append(adId);
            sb5.append(", creativeId:");
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                creativeId = awemeRawAdLIZIZ3.getCreativeId();
            } else {
                creativeId = null;
            }
            sb5.append(creativeId);
            ALog.i("XGroundServiceImpl", StringBuilderCache.release(sb5));
            z2 = false;
        } else {
            Set<String> set = LIZIZ;
            if (CollectionsKt___CollectionsKt.contains(set, aweme.getAid())) {
                z2 = true;
            } else {
                Activity activity = entranceHost.getActivity();
                NetworkUtils.NetworkType networkTypeWithCert = NetworkUtils.getNetworkTypeWithCert(activity, TokenCert.Companion.with("bpea-xground_service_networktype"));
                if (NetworkUtils.isNetworkAvailable(activity) && networkTypeWithCert.getValue() != NetworkUtils.NetworkType.MOBILE_2G.getValue() && networkTypeWithCert.getValue() != NetworkUtils.NetworkType.MOBILE_3G.getValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("networkType:");
                sb6.append(networkTypeWithCert.getValue());
                ALog.i("XGroundServiceImpl", StringBuilderCache.release(sb6));
                if (z2) {
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    set.add(aid);
                } else {
                    entranceHost.getEnterFrom();
                    C1313980kBl c1313980kBl = new C1313980kBl(aweme);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("cur_speed", (long) C20049013Px.LJ().getSpeed());
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    c1313980kBl.LIZIZ("not_show_enter_button", mapBuilder);
                }
            }
        }
        if (z2) {
            if (LJFF(aweme)) {
                Activity activity2 = entranceHost.getActivity();
                if (activity2 == null && (activity2 = ActivityStack.getMainActivity()) == null) {
                    ALog.e("AdXGround", "xplayer activity is null");
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("desc, ");
                sb7.append(aweme.getDesc());
                ALog.i("XGroundServiceImpl", StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("author, ");
                User author = aweme.getAuthor();
                if (author != null) {
                    jSONString = FormatExtensionKtKt.toJSONString(author);
                } else {
                    jSONString = null;
                }
                sb8.append(jSONString);
                ALog.i("XGroundServiceImpl", StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("raw_ad_data:");
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ4 != null) {
                    jSONString2 = FormatExtensionKtKt.toJSONString(awemeRawAdLIZIZ4);
                } else {
                    jSONString2 = null;
                }
                sb9.append(jSONString2);
                ALog.i("XGroundServiceImpl", StringBuilderCache.release(sb9));
                if (activity2 != null) {
                    xGroundEntrance = AdXPlayerService.Companion.get().provideAdXGroundEntrance(activity2, C19766512Fg.LIZ(aweme, AwemeRawAdExtensions.LIZIZ(aweme), aweme.getRequestId(), aweme.getAuthor()), false);
                }
            } else {
                xGroundEntrance = new XGroundEntrance(aweme, entranceHost);
            }
            this.LIZ = xGroundEntrance;
            return;
        }
        if (!LJFF(aweme)) {
            return;
        }
        Activity activity3 = entranceHost.getActivity();
        if (activity3 == null && (activity3 = ActivityStack.getMainActivity()) == null) {
            ALog.e("AdXGround", "entrance activity is null");
        } else {
            this.LIZ = AdXPlayerService.Companion.get().provideAdXGroundEntrance(activity3, C19766512Fg.LIZ(aweme, AwemeRawAdExtensions.LIZIZ(aweme), aweme.getRequestId(), aweme.getAuthor()), true);
        }
    }
}
