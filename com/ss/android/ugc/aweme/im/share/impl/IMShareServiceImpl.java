package com.ss.android.ugc.aweme.im.share.impl;

import X.AbstractC1848550y5y;
import X.AbstractC391050FEu;
import X.C098S;
import X.C1082370eAC;
import X.C1837340xnt;
import X.C1840530xt2;
import X.C1844310xz8;
import X.C1846430y2Y;
import X.C1846490y2e;
import X.C1846710y30;
import X.C1849180y6z;
import X.C1856490yIm;
import X.C1856520yIp;
import X.InterfaceC1066480dkZ;
import X.InterfaceC1066490dka;
import X.InterfaceC1070230dqc;
import X.InterfaceC1082490eAO;
import X.InterfaceC1090110eMg;
import X.InterfaceC498090JYm;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelAddSearchExp;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelPostScriptUIOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSharePanelListRefactorExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact;
import com.ss.android.ugc.aweme.im.share.api.IIMShareService;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMEnableMarkTimeShareAwemeTypeSettings;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMEnableMarkTimeShareVideoDurationExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareContactListRefactorExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelAddFlow;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareVideoSupportMarkTimeExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.NewSharePanelRefactorExp;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptComponent;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptComponentV2;
import com.ss.android.ugc.aweme.im.share.sharelist.IMShareContactListComponent;
import com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager;
import com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper;
import com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger;
import com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser;
import com.ss.android.ugc.aweme.im.share.utils.IMShareUtils;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import defpackage.g3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMShareServiceImpl implements IIMShareService {
    public static volatile IMShareServiceImpl LIZ;

    public static IMShareServiceImpl LJIILLIIL() {
        if (LIZ == null) {
            synchronized (IMShareServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMShareServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC1066490dka LJIIL() {
        return new C1844310xz8();
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJI() {
        IMSharePanelListRefactorExp.LIZ.getClass();
        if (C098S.LIZ(Boolean.valueOf(IMSharePanelListRefactorExp.LIZ()))) {
            return;
        }
        ShareContactRequestTrigger.LIZJ(ShareContactRequestTrigger.TriggerSource.ColdUp);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final IMContact getSharePanelFlowContact() {
        String string;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        final IMContact iMContactLJFF = platformAbility.getFlowBiz().LJFF();
        String string2 = null;
        if (!(iMContactLJFF instanceof IMContact)) {
            iMContactLJFF = null;
        }
        if (!IMSharePanelAddFlow.LIZ() || iMContactLJFF == null) {
            return null;
        }
        IMShareFlowContact iMShareFlowContact = new IMShareFlowContact() { // from class: com.ss.android.ugc.aweme.im.share.utils.FlowSharePanelHelper$toIMShareFlowContact$1
            @Override // com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact, com.ss.android.ugc.aweme.im.service.model.IMContact
            public String getSecUid() {
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact, com.ss.android.ugc.aweme.im.service.model.IMContact
            public String toUidString() {
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
            public boolean isStickTop() {
                return iMContactLJFF.isStickTop();
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact, com.ss.android.ugc.aweme.im.service.model.IMContact
            public UrlModel getDisplayAvatar() {
                UrlModel displayAvatar = iMContactLJFF.getDisplayAvatar();
                Intrinsics.checkNotNullExpressionValue(displayAvatar, "getDisplayAvatar(...)");
                return displayAvatar;
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact, com.ss.android.ugc.aweme.im.service.model.IMContact
            public String getDisplayName() {
                String displayName = iMContactLJFF.getDisplayName();
                Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
                return displayName;
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact, com.ss.android.ugc.aweme.im.service.model.IMContact
            public String getNickName() {
                String displayName = iMContactLJFF.getDisplayName();
                Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
                return displayName;
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact, com.ss.android.ugc.aweme.im.service.model.IMContact
            public String getUserName() {
                String displayName = iMContactLJFF.getDisplayName();
                Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
                return displayName;
            }
        };
        String strLJIIIZ = platformAbility.getFlowBiz().LJIIIZ();
        Object extra = iMContactLJFF.getExtra(platformAbility.getFlowBiz().LJIIIZ());
        if (extra != null) {
            string = extra.toString();
        } else {
            string = null;
        }
        iMShareFlowContact.putExtra(strLJIIIZ, string);
        String strLJI = platformAbility.getFlowBiz().LJI();
        Object extra2 = iMContactLJFF.getExtra(platformAbility.getFlowBiz().LJI());
        if (extra2 != null) {
            string2 = extra2.toString();
        }
        iMShareFlowContact.putExtra(strLJI, string2);
        iMShareFlowContact.setUserSource(iMContactLJFF.getUserSource());
        return iMShareFlowContact;
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final String LIZIZ(SharePackage sharePackage) {
        return IMShareUtils.LIZIZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC1066480dkZ LIZLLL(C1849180y6z params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return IMShareUtils.LIZLLL(params);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC1082490eAO LJFF(C1082370eAC config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new IMShareContactListComponent(config);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void addExternalDataSource(List<? extends AbstractC391050FEu> sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        if (!IMShareContactListRefactorExp.LIZ()) {
            return;
        }
        ExternalDataSourceManager.LIZ(sourceList);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void removeExternalDataSource(List<String> sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        if (!IMShareContactListRefactorExp.LIZ()) {
            return;
        }
        ExternalDataSourceManager.LIZJ(sourceList);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final Context LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (IMSharePanelAddSearchExp.LIZ()) {
            return ZoomUtils.LJIILL(context, C1846710y30.LIZ, true);
        }
        return context;
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJIIJ(final SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        final int i = sharePackage.getExtras().getInt("panel_level", 1);
        new AbstractC1848550y5y(i, sharePackage) { // from class: X.0y5x
            {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                LJ(new C1848510y5u(sharePackage));
            }
        }.report();
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJIIJJI(List<? extends IMContact> contacts) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        IMSharePanelListRefactorExp.LIZ.getClass();
        if (C098S.LIZ(Boolean.valueOf(IMSharePanelListRefactorExp.LIZ()))) {
            return;
        }
        UpdateContactHelper.LJ(contacts);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC1090110eMg LJII(C1846430y2Y config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Lazy lazy = NewSharePanelRefactorExp.LIZ;
        String str = config.LJIJJ;
        if (str == null) {
            str = "";
        }
        if (NewSharePanelRefactorExp.LIZIZ(str) && ((C1846490y2e) IMSharePanelPostScriptUIOpt.LIZIZ.getValue()).LIZLLL() && !IMSharePanelPostScriptUIOpt.LIZIZ()) {
            return new IMSharePostscriptComponentV2(config);
        }
        return new IMSharePostscriptComponent(config);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJIIIZ(boolean z) {
        IMSharePanelListRefactorExp.LIZ.getClass();
        if (C098S.LIZ(Boolean.valueOf(IMSharePanelListRefactorExp.LIZ()))) {
            return;
        }
        C1856490yIm.LIZ = null;
        C1856490yIm.LIZIZ.clear();
        C1856490yIm.LIZJ = null;
        C1856490yIm.LIZLLL = null;
        C1856490yIm.LJ = null;
        if (z) {
            ShareContactRequestTrigger.LIZJ(ShareContactRequestTrigger.TriggerSource.Login);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC498090JYm LJIILIIL(int i, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new ShareContactStrategyParser(scene, i, 4);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJIILJJIL(String scene, Function1<? super List<? extends IMContact>, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        C1856520yIp.LIZ(scene, resultCallback);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final View LJ(MutableLiveData<Boolean> mutableLiveData, MutableLiveData<Pair<String, List<IMContact>>> mutableLiveData2, C1840530xt2 payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new g3(mutableLiveData2, payload).c;
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final String LIZ(DmtTextView view, String str, String str2, Context context) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        return IMShareUtils.LJFF(view, str, str2, context);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final InterfaceC1070230dqc LIZJ(String str, ViewGroup viewGroup, SharePackage sharePackage, Boolean bool, Boolean bool2) {
        return IMShareUtils.LIZ(str, viewGroup, sharePackage, bool, bool2);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareService
    public final void LJIILL(String panelSource, SharePackage sharePackage, Aweme aweme, Long l, boolean z) {
        Bundle extras;
        Bundle extras2;
        String str;
        Intrinsics.checkNotNullParameter(panelSource, "panelSource");
        if (!IMShareVideoSupportMarkTimeExp.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordStartShareInfo fail, panelSource=");
            sb.append(panelSource);
            sb.append(", 未命中实验");
            IMShareUtils.LJIIIIZZ(StringBuilderCache.release(sb));
            return;
        }
        Integer numValueOf = null;
        if (aweme != null && aweme.getVideo() != null) {
            if (l != null && l.longValue() >= 0) {
                int duration = 0;
                if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null) {
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("percent_duration", l.toString());
                    Intrinsics.checkNotNull(aweme.getVideo());
                    pairArr[1] = TuplesKt.to("percent", String.valueOf((l.longValue() * 1.0f) / r0.getDuration()));
                    if (z) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    pairArr[2] = TuplesKt.to("is_finish", str);
                    C1837340xnt.LIZJ(extras2, "start_share_params", MapsKt__MapsKt.mutableMapOf(pairArr));
                }
                ArrayList<Integer> arrayList = IMEnableMarkTimeShareAwemeTypeSettings.LIZ;
                int awemeType = aweme.getAwemeType();
                ArrayList<Integer> arrayList2 = (ArrayList) IMEnableMarkTimeShareAwemeTypeSettings.LIZIZ.getValue();
                if (arrayList2 == null) {
                    arrayList2 = IMEnableMarkTimeShareAwemeTypeSettings.LIZ;
                }
                if (!arrayList2.contains(Integer.valueOf(awemeType))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("recordStartShareInfo fail, panelSource=");
                    sb2.append(panelSource);
                    sb2.append(", awemeType=");
                    sb2.append(aweme.getAwemeType());
                    sb2.append("不符合预期");
                    IMShareUtils.LJIIIIZZ(StringBuilderCache.release(sb2));
                    return;
                }
                Video video = aweme.getVideo();
                if (video != null) {
                    duration = video.getDuration();
                }
                Lazy lazy = IMEnableMarkTimeShareVideoDurationExp.LIZ;
                if (duration < ((Number) lazy.getValue()).intValue() * 1000) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("recordStartShareInfo fail, panelSource=");
                    sb3.append(panelSource);
                    sb3.append(", duration=");
                    Video video2 = aweme.getVideo();
                    if (video2 != null) {
                        numValueOf = Integer.valueOf(video2.getDuration());
                    }
                    sb3.append(numValueOf);
                    sb3.append("不符合预期, 最低");
                    sb3.append(((Number) lazy.getValue()).intValue());
                    sb3.append((char) 31186);
                    IMShareUtils.LJIIIIZZ(StringBuilderCache.release(sb3));
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("recordStartShareInfo success, panelSource=");
                sb4.append(panelSource);
                sb4.append(", awemeid=");
                sb4.append(aweme.getAid());
                sb4.append(", awemeType=");
                sb4.append(aweme.getAwemeType());
                sb4.append(", duration=");
                Video video3 = aweme.getVideo();
                if (video3 != null) {
                    numValueOf = Integer.valueOf(video3.getDuration());
                }
                sb4.append(numValueOf);
                sb4.append(", currentPosition=");
                sb4.append(l);
                IMShareUtils.LJIIIIZZ(StringBuilderCache.release(sb4));
                if (sharePackage == null || (extras = sharePackage.getExtras()) == null) {
                    return;
                }
                extras.putInt("share_with_timestamp", Math.max(1, (int) (l.longValue() / 1000)));
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("recordStartShareInfo fail, panelSource=");
            sb5.append(panelSource);
            sb5.append(", currentPosition=null不符合预期");
            IMShareUtils.LJIIIIZZ(StringBuilderCache.release(sb5));
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("recordStartShareInfo fail, panelSource=");
        sb6.append(panelSource);
        sb6.append(", aweme.video=null不符合预期");
        IMShareUtils.LJIIIIZZ(StringBuilderCache.release(sb6));
    }
}
