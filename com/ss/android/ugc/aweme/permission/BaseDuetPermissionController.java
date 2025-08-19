package com.ss.android.ugc.aweme.permission;

import X.C086200Dx;
import X.C086400Dz;
import X.C20690415r1;
import X.C20722715wE;
import com.ss.android.ugc.aweme.privacy.model.PrivacyActionType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class BaseDuetPermissionController<T extends C20690415r1> extends AbsPermissionChecker<T> {
    public final int[] LJIIIIZZ = {0, 1, 4, 29, 30, 32, 33, 52, 53, 54, 55, 56, 51, 61, 62, 66, 67, 109, 110, 118, 201, 68, 151};
    public final boolean LJIIIZ = true;

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final String LJ() {
        return "不可以合拍";
    }

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final boolean LJFF() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final PrivacyActionType LJIIJJI() {
        return PrivacyActionType.DUET;
    }

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final boolean LJI() {
        if (!C086200Dx.LIZ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1349550l78
    public final void LIZ(List<C20722715wE<T>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (C086400Dz.LIZ) {
            LJIIL(list);
        } else {
            LJIIIIZZ(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final void LJIIL(List<C20722715wE<T>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new C20722715wE("一起看场景", AFLambdaS356S0000000_4.get$arr$(491)));
        arrayList.add(new C20722715wE("未命中合拍实验", AFLambdaS386S0000000_28.get$arr$(109)));
        arrayList.add(new C20722715wE("server合拍权限校验结果为不可用", AFLambdaS386S0000000_28.get$arr$(110)));
        arrayList.add(new C20722715wE("未命中图文合拍实验", AFLambdaS356S0000000_4.get$arr$(492)));
        arrayList.add(new C20722715wE("转发新框架新框架下的结构", new ALambdaS912S0100000_28(this, 313)));
    }

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final void LJIIIIZZ(List<C20722715wE<T>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new C20722715wE("未满足合拍视频时长限制", new ALambdaS912S0100000_28(this, 309)));
        arrayList.add(new C20722715wE("广告侧设置关闭合拍", AFLambdaS386S0000000_28.get$arr$(106)));
        arrayList.add(new C20722715wE("用户关闭合拍权限", new ALambdaS912S0100000_28(this, 311)));
        arrayList.add(new C20722715wE("无音乐版权", new ALambdaS912S0100000_28(this, 312)));
        arrayList.add(new C20722715wE("服务端控制字段allow_duet为false", AFLambdaS356S0000000_4.get$arr$(488)));
        arrayList.add(new C20722715wE("服务端控制字段can_duet为false", AFLambdaS386S0000000_28.get$arr$(107)));
        arrayList.add(new C20722715wE("定时发布作品", AFLambdaS356S0000000_4.get$arr$(489)));
        arrayList.add(new C20722715wE("已删除作品", AFLambdaS356S0000000_4.get$arr$(490)));
        arrayList.add(new C20722715wE("审核下架作品", AFLambdaS386S0000000_28.get$arr$(108)));
        arrayList.add(new C20722715wE("不可播放", AFLambdaS356S0000000_4.get$arr$(483)));
        arrayList.add(new C20722715wE("非自己的非公开作品且未解耦", new ALambdaS912S0100000_28(this, 305)));
        arrayList.add(new C20722715wE("非自己的私密视频", new ALambdaS912S0100000_28(this, 306)));
        arrayList.add(new C20722715wE("vr视频", AFLambdaS386S0000000_28.get$arr$(103)));
        arrayList.add(new C20722715wE("不可合拍的视频类型", new ALambdaS912S0100000_28(this, 307)));
        arrayList.add(new C20722715wE("政务号视频", new ALambdaS912S0100000_28(this, 308)));
        arrayList.add(new C20722715wE("一闪而过视频", AFLambdaS356S0000000_4.get$arr$(484)));
        arrayList.add(new C20722715wE("付费视频", AFLambdaS356S0000000_4.get$arr$(485)));
        arrayList.add(new C20722715wE("完整直播回放视频", AFLambdaS386S0000000_28.get$arr$(104)));
        arrayList.add(new C20722715wE("一起看场景", AFLambdaS356S0000000_4.get$arr$(486)));
        arrayList.add(new C20722715wE("未命中合拍实验", AFLambdaS386S0000000_28.get$arr$(105)));
        arrayList.add(new C20722715wE("转发新框架新框架下的结构", new ALambdaS912S0100000_28(this, 310)));
        arrayList.add(new C20722715wE("未命中图文合拍实验", AFLambdaS356S0000000_4.get$arr$(487)));
    }
}
