package kotlin.jvm.internal;

import X.C0QHJ;
import X.C0QHP;
import X.C1463560o51;
import X.C1486800ogV;
import X.C1608610rqy;
import X.C1621630sBy;
import X.C638960Ov5;
import X.C661940Pr3;
import X.C661950Pr4;
import X.C661960Pr5;
import X.C661970Pr6;
import X.C941030aUE;
import X.InterfaceC639050OvE;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastLiveStreamPool;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiHelper;
import com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget;
import com.bytedance.android.live.liveinteract.utils.MultiScenePreviewStatisticsUtils;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.SilenceOperateView;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public class ALambdaS140S1100000_15 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1100000_15(Ref.BooleanRef booleanRef, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.s0 = str;
    }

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
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS140S1100000_15 aLambdaS140S1100000_15, Object obj) {
        C0QHJ c0qhj = (C0QHJ) aLambdaS140S1100000_15.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("watchdog timeout, ");
        sb.append(aLambdaS140S1100000_15.s0);
        c0qhj.LJIIIIZZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS140S1100000_15 aLambdaS140S1100000_15, Object obj) {
        ((C661940Pr3) aLambdaS140S1100000_15.l1).LIZJ.put(aLambdaS140S1100000_15.s0, new BitmapDrawable(C1621630sBy.LJIJI(), (Bitmap) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS140S1100000_15 aLambdaS140S1100000_15, Object obj) {
        C0QHP linkRegionService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkRegionService();
        if (linkRegionService != null) {
            linkRegionService.M71("", false, true);
            linkRegionService.M71(aLambdaS140S1100000_15.s0, true, false);
        }
        C0QHJ c0qhj = (C0QHJ) aLambdaS140S1100000_15.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable success, from = removeAndEnableWithDelay, linkRegionService = ");
        sb.append(linkRegionService);
        c0qhj.LJIIIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS140S1100000_15 aLambdaS140S1100000_15, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ((C661970Pr6) aLambdaS140S1100000_15.l1).LIZIZ.put(aLambdaS140S1100000_15.s0, new BitmapDrawable(C1621630sBy.LJIJI(), bitmap));
        ((C661970Pr6) aLambdaS140S1100000_15.l1).LIZJ.put(aLambdaS140S1100000_15.s0, bitmap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS140S1100000_15 aLambdaS140S1100000_15, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ((C661950Pr4) aLambdaS140S1100000_15.l1).LIZIZ.put(aLambdaS140S1100000_15.s0, new BitmapDrawable(C1621630sBy.LJIJI(), bitmap));
        ((C661950Pr4) aLambdaS140S1100000_15.l1).LIZJ.put(aLambdaS140S1100000_15.s0, bitmap);
        ((C661950Pr4) aLambdaS140S1100000_15.l1).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS140S1100000_15 aLambdaS140S1100000_15, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ((C661960Pr5) aLambdaS140S1100000_15.l1).LIZIZ.put(aLambdaS140S1100000_15.s0, new BitmapDrawable(C1621630sBy.LJIJI(), bitmap));
        ((C661960Pr5) aLambdaS140S1100000_15.l1).LIZJ.put(aLambdaS140S1100000_15.s0, bitmap);
        ((C661960Pr5) aLambdaS140S1100000_15.l1).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS140S1100000_15 aLambdaS140S1100000_15, Object obj) {
        Pair pair = (Pair) obj;
        ((LivePreviewMultiLinkCommonWidget) aLambdaS140S1100000_15.l1).x = (String) pair.getFirst();
        ParseSeiData parseSeiData = (ParseSeiData) pair.getSecond();
        if (parseSeiData != null && parseSeiData.LIZ >= 3) {
            ((LivePreviewMultiLinkCommonWidget) aLambdaS140S1100000_15.l1).v = parseSeiData;
        }
        LivePreviewMultiLinkCommonWidget livePreviewMultiLinkCommonWidget = (LivePreviewMultiLinkCommonWidget) aLambdaS140S1100000_15.l1;
        livePreviewMultiLinkCommonWidget.getClass();
        if (parseSeiData != null && parseSeiData.LIZ != 0) {
            MultiScenePreviewStatisticsUtils multiScenePreviewStatisticsUtils = livePreviewMultiLinkCommonWidget.q;
            if (multiScenePreviewStatisticsUtils == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiScenePreviewStatistics");
                multiScenePreviewStatisticsUtils = null;
            }
            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiScenePreviewStatisticsUtils, "first_sei_load", 0L, 2, null);
        }
        LiveSeiHelper liveSeiHelper = ((LivePreviewMultiLinkCommonWidget) aLambdaS140S1100000_15.l1).j;
        if (liveSeiHelper != null) {
            liveSeiHelper.updateSei(aLambdaS140S1100000_15.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS140S1100000_15 aLambdaS140S1100000_15, Object obj) {
        Object userId;
        List<IAnchorLinkUserBridge> mLinkUsers = ((IRoomLinkMicSyncData) ((C1608610rqy) obj).LIZIZ).getMLinkUsers();
        Intrinsics.checkNotNullExpressionValue(mLinkUsers, "getMLinkUsers(...)");
        String str = aLambdaS140S1100000_15.s0;
        Iterator<T> it = mLinkUsers.iterator();
        while (true) {
            userId = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            IBaseUser baseUser = ((IAnchorLinkUserBridge) next).getBaseUser();
            if (baseUser != null) {
                userId = baseUser.getUserId();
            }
            if (Intrinsics.areEqual(userId, str)) {
                userId = next;
                break;
            }
        }
        IAnchorLinkUserBridge iAnchorLinkUserBridge = (IAnchorLinkUserBridge) userId;
        if (iAnchorLinkUserBridge != null) {
            SilenceOperateView silenceOperateView = (SilenceOperateView) aLambdaS140S1100000_15.l1;
            if (iAnchorLinkUserBridge.getSilenceStatus() == 0) {
                HSImageView musicOperateIv = silenceOperateView.getMusicOperateIv();
                if (musicOperateIv != null) {
                    musicOperateIv.setBackgroundResource(R.drawable.__res_0x7f087237);
                }
            } else {
                HSImageView musicOperateIv2 = silenceOperateView.getMusicOperateIv();
                if (musicOperateIv2 != null) {
                    musicOperateIv2.setBackgroundResource(R.drawable.__res_0x7f0871bb);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS140S1100000_15 aLambdaS140S1100000_15, Object obj) {
        C1463560o51 c1463560o51;
        String str;
        C941030aUE it = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Ref.BooleanRef) aLambdaS140S1100000_15.l1).element) {
            ((RoomCreateInfo) it.data).P0 = null;
        } else {
            RoomCreateInfo roomCreateInfo = (RoomCreateInfo) it.data;
            if (roomCreateInfo != null && (c1463560o51 = roomCreateInfo.P0) != null && (str = c1463560o51.c) != null) {
                String str2 = aLambdaS140S1100000_15.s0;
                JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), str).getAsJsonObject();
                if (asJsonObject.has("PushBase")) {
                    JsonObject asJsonObject2 = asJsonObject.get("PushBase").getAsJsonObject();
                    if (asJsonObject2.has("width")) {
                        C1463560o51 c1463560o512 = ((RoomCreateInfo) it.data).P0;
                        Intrinsics.checkNotNull(c1463560o512);
                        c1463560o512.h = asJsonObject2.get("width").getAsInt();
                    }
                    if (asJsonObject2.has("height")) {
                        C1463560o51 c1463560o513 = ((RoomCreateInfo) it.data).P0;
                        Intrinsics.checkNotNull(c1463560o513);
                        c1463560o513.i = asJsonObject2.get("height").getAsInt();
                    }
                }
                C1463560o51 c1463560o514 = ((RoomCreateInfo) it.data).P0;
                Intrinsics.checkNotNull(c1463560o514);
                Intrinsics.checkNotNull(str2);
                c1463560o514.getClass();
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c1463560o514.j = str2;
                Lazy lazy = NewStartLiveFragmentConfig.LIZ;
                if (NewStartLiveFragmentConfig.LIZ(null)) {
                    if (NewStartLiveFragmentConfig.LIZLLL()) {
                        HashMap<String, InterfaceC639050OvE> map = BroadcastLiveStreamPool.LIZ;
                        C638960Ov5 c638960Ov5 = new C638960Ov5(str, null);
                        ActivityUtil.LIZ.getClass();
                        BroadcastLiveStreamPool.LIZJ("CreateInfoReady", c638960Ov5, ActivityUtil.LIZLLL(), true);
                        return it;
                    }
                    if (BroadcastLiveStreamPool.LJI) {
                        C638960Ov5 c638960Ov52 = new C638960Ov5(str, null);
                        ActivityUtil.LIZ.getClass();
                        BroadcastLiveStreamPool.LIZJ("CreateInfoReady", c638960Ov52, ActivityUtil.LIZLLL(), true);
                        return it;
                    }
                    BroadcastLiveStreamPool.LJFF(str);
                    return it;
                }
            }
        }
        return it;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1100000_15(String str, SilenceOperateView silenceOperateView, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = silenceOperateView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1100000_15(String str, C0QHJ c0qhj, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0qhj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1100000_15(LivePreviewMultiLinkCommonWidget livePreviewMultiLinkCommonWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = livePreviewMultiLinkCommonWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1100000_15(C661970Pr6 c661970Pr6, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c661970Pr6;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1100000_15(C0QHJ c0qhj, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0qhj;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1100000_15(C661950Pr4 c661950Pr4, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c661950Pr4;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1100000_15(C661960Pr5 c661960Pr5, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c661960Pr5;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1100000_15(C661940Pr3 c661940Pr3, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c661940Pr3;
        this.s0 = str;
    }
}
