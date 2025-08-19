package com.ss.android.ugc.aweme.im.abtest;

import X.C1727180uwD;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_pet_ai_publish_config")
/* loaded from: classes29.dex */
public final class IMPetAIMsgPublishExp {

    @Group(isDefault = true, value = "默认值")
    public static final C1727180uwD LIZ;
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final long LIZLLL;

    public static C1727180uwD LIZ() {
        return (C1727180uwD) LIZIZ.getValue();
    }

    static {
        long jLongValue;
        C1727180uwD c1727180uwD = new C1727180uwD(1, 1753718400L, 50, "已选消息条数大于50，不支持发布作品", "为保护隐私，将不显示精灵和私聊对方的昵称", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"精灵聊天", "小火人说话"}), null, null, null);
        boolean z = false;
        Integer numValueOf = Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
        Integer numValueOf2 = Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        Integer numValueOf3 = Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
        Integer numValueOf4 = Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE);
        Integer numValueOf5 = Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W);
        c1727180uwD.LJIIJ(MapsKt__MapsKt.mapOf(TuplesKt.to("5", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{501, 507, 508, numValueOf, numValueOf2, numValueOf3, numValueOf4, 515, 516, 519, 520})), TuplesKt.to("7", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 700, 703, 712, 714, 715, 716, numValueOf5, 773, 774})), TuplesKt.to("8", CollectionsKt__CollectionsJVMKt.listOf(804)), TuplesKt.to("27", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2702, 2703, 2704})), TuplesKt.to("30", CollectionsKt__CollectionsJVMKt.listOf(0)), TuplesKt.to("77", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 7701, 7702})), TuplesKt.to("154", CollectionsKt__CollectionsJVMKt.listOf(15400)), TuplesKt.to("110", CollectionsKt__CollectionsJVMKt.listOf(110215))));
        c1727180uwD.LJIIJJI(MapsKt__MapsKt.mapOf(TuplesKt.to("5", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{501, 507, 508, numValueOf, numValueOf2, numValueOf3, numValueOf4, 515, 516, 519, 520})), TuplesKt.to("7", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 700, 703, 712, 714, 715, 716, numValueOf5, 773, 774})), TuplesKt.to("8", CollectionsKt__CollectionsJVMKt.listOf(804)), TuplesKt.to("27", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2702, 2703, 2704})), TuplesKt.to("30", CollectionsKt__CollectionsJVMKt.listOf(0)), TuplesKt.to("77", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 7701, 7702}))));
        c1727180uwD.LJIIIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("8000", "[视频消息]")));
        LIZ = c1727180uwD;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(201));
        if (LIZ().LIZ() == 1) {
            z = true;
        }
        LIZJ = z;
        Long lLJFF = LIZ().LJFF();
        if (lLJFF != null) {
            jLongValue = lLJFF.longValue();
        } else {
            jLongValue = 1753718400;
        }
        LIZLLL = jLongValue * 1000;
    }
}
