package kotlin.jvm.internal;

import X.C0KJI;
import X.C1724660us9;
import X.C1733220v5x;
import X.C21621719cq;
import X.C519590KJe;
import X.InterfaceC534120KqN;
import X.InterfaceC538910Ky6;
import X.InterfaceC538920Ky7;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.collect.CollectMusicManager;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfigDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControlDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditorDSL;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creation.PoiInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS10S1210000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S1210000_12 aLambdaS10S1210000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPreSendMessage(aLambdaS10S1210000_12.s0, (List) aLambdaS10S1210000_12.l1, aLambdaS10S1210000_12.z3, (C1724660us9) aLambdaS10S1210000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S1210000_12 aLambdaS10S1210000_12, Object obj) {
        String str;
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        if (aLambdaS10S1210000_12.z3) {
            str = "IMRPEditorCompileAndClosePageFlowControl";
        } else {
            str = "EditorCompileAndClosePageFlowControl";
        }
        next.setActionTag(str);
        if (aLambdaS10S1210000_12.z3) {
            next.setActionParams(aLambdaS10S1210000_12.s0);
        }
        C519590KJe c519590KJe = (C519590KJe) aLambdaS10S1210000_12.l2;
        C0KJI c0kji = (C0KJI) aLambdaS10S1210000_12.l1;
        c519590KJe.getClass();
        if (C519590KJe.LJ(c0kji)) {
            next.setUiTag("FinancialMangoFlowControlUIEditor");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S1210000_12 aLambdaS10S1210000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.init(AFLambdaS365S0000000_12.get$arr$(282));
        editor.back(AFLambdaS365S0000000_12.get$arr$(283));
        editor.next(new ALambdaS10S1210000_12(aLambdaS10S1210000_12.z3, aLambdaS10S1210000_12.s0, (C519590KJe) aLambdaS10S1210000_12.l2, (C0KJI) aLambdaS10S1210000_12.l1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS10S1210000_12 aLambdaS10S1210000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.editor(new ALambdaS10S1210000_12(aLambdaS10S1210000_12.z3, aLambdaS10S1210000_12.s0, (C519590KJe) aLambdaS10S1210000_12.l2, (C0KJI) aLambdaS10S1210000_12.l1, 2));
        flowConfig.camera(AFLambdaS365S0000000_12.get$arr$(285));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS10S1210000_12 aLambdaS10S1210000_12, Object obj) {
        ArrayList<InterfaceC538920Ky7> arrayList = ((CollectMusicManager) aLambdaS10S1210000_12.l2).LIZLLL;
        String str = aLambdaS10S1210000_12.s0;
        boolean z = aLambdaS10S1210000_12.z3;
        Iterator<InterfaceC538920Ky7> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str, z);
        }
        InterfaceC538910Ky6 interfaceC538910Ky6 = (InterfaceC538910Ky6) aLambdaS10S1210000_12.l1;
        if (interfaceC538910Ky6 != null) {
            interfaceC538910Ky6.onSuccess(aLambdaS10S1210000_12.z3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS10S1210000_12 aLambdaS10S1210000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        videoComposer.mv(new ALambdaS13S1110000_12(aLambdaS10S1210000_12.s0, (String) aLambdaS10S1210000_12.l1, (List<String>) aLambdaS10S1210000_12.z3, true));
        videoComposer.music(new ALambdaS896S0100000_12((VideoPublishEditModel) aLambdaS10S1210000_12.l2, 730));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS10S1210000_12 aLambdaS10S1210000_12, Object obj) {
        String string;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setEnterFrom("prop_feed");
        bizData.setShootWay(aLambdaS10S1210000_12.s0);
        Bundle bundle = ((PropDetailFeedPanel) aLambdaS10S1210000_12.l2).T2;
        if (bundle != null) {
            string = bundle.getString("shoot_enter_from");
        } else {
            string = null;
        }
        bizData.setShootEnterFrom(string);
        bizData.setImageTemplateSticker(Boolean.valueOf(aLambdaS10S1210000_12.z3));
        bizData.activity(new ALambdaS896S0100000_12((PropDetailFeedPanel) aLambdaS10S1210000_12.l2, 669));
        bizData.getCoreTrackParams().putAll(((PropDetailFeedPanel) aLambdaS10S1210000_12.l2).C());
        CommonUtilsKt.LIZ(bizData.getCoreTrackParams(), C21621719cq.LJII((Aweme) aLambdaS10S1210000_12.l1, ((PropDetailFeedPanel) aLambdaS10S1210000_12.l2).P2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS10S1210000_12 aLambdaS10S1210000_12, Object obj) {
        String str;
        String str2;
        String str3;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS10S1210000_12.s0);
        bizData.setShootWay(((ShareDataWrapService) aLambdaS10S1210000_12.l2).LIZIZ.LJIIJ());
        bizData.setEnterFrom("open_platform_share");
        if (((BaseShareContext) aLambdaS10S1210000_12.l1).mTargetSceneType == 2) {
            str = "_publish";
        } else {
            str = "_edit";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open_platform_share");
        sb.append(str);
        bizData.setShootEnterFrom(StringBuilderCache.release(sb));
        if (aLambdaS10S1210000_12.z3) {
            str2 = "image";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        bizData.setContentType(str2);
        bizData.setContentSource("upload");
        PoiDetail poiDetail = ((ShareDataWrapService) aLambdaS10S1210000_12.l2).LIZIZ.LJJIIZ;
        if (poiDetail != null) {
            PoiInfo poiInfo = new PoiInfo(null, null, null, null, null);
            poiInfo.setPoiId(poiDetail.getPoiId());
            poiInfo.setPoiName(poiDetail.getPoiName());
            bizData.setPoi(poiInfo);
        }
        HashMap map = new HashMap();
        map.put("open_land_page_type", "edit_page");
        List<String> list = Utils.LIZ;
        BaseShareContext shareContext = (BaseShareContext) aLambdaS10S1210000_12.l1;
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        int shareMobType = shareContext.getShareMobType() & 61440;
        String str4 = "2";
        if (shareMobType == 4096) {
            str3 = "2";
        } else if (shareMobType != 12288) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "3";
        }
        if (!TextUtils.isEmpty(shareContext.mClientKey)) {
            str4 = str3;
        }
        map.put("open_platform_share_from", str4);
        map.put("is_open_platform", ProfileManager.VERSION);
        map.put("opensdk_type", "shoot");
        String str5 = ((BaseShareContext) aLambdaS10S1210000_12.l1).mClientKey;
        if (str5 == null) {
            str5 = "";
        }
        map.put("client_key", str5);
        bizData.setPublishTrackJson(map);
        HashMap map2 = new HashMap();
        map2.put("enter_video_edit_page", map);
        bizData.setComposerMob(map2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1210000_12(boolean z, String str, C519590KJe c519590KJe, C0KJI c0kji, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.s0 = str;
        this.l2 = c519590KJe;
        this.l1 = c0kji;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1210000_12(String str, PropDetailFeedPanel propDetailFeedPanel, boolean z, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = propDetailFeedPanel;
        this.z3 = z;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1210000_12(String str, ShareDataWrapService shareDataWrapService, BaseShareContext baseShareContext, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = shareDataWrapService;
        this.l1 = baseShareContext;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S1210000_12(String str, String str2, List<C1733220v5x> list, boolean z, C1724660us9 c1724660us9) {
        super(1);
        this.$t = c1724660us9;
        this.s0 = str;
        this.l1 = str2;
        this.z3 = list;
        this.l2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S1210000_12(String str, String str2, List<String> list, boolean z, VideoPublishEditModel videoPublishEditModel) {
        super(1);
        this.$t = videoPublishEditModel;
        this.s0 = str;
        this.l1 = str2;
        this.z3 = list;
        this.l2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1210000_12(CollectMusicManager collectMusicManager, InterfaceC538910Ky6 interfaceC538910Ky6, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = collectMusicManager;
        this.l1 = interfaceC538910Ky6;
        this.z3 = z;
        this.s0 = str;
    }
}
