package com.ss.android.ugc.aweme.feed.viewholder.generator;

import X.C2401111IsM;
import X.C909400ZfD;
import X.C920120ZwV;
import X.InterfaceC922420a0D;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.basic.utils.NearbyStateMobHelper;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DetailNearbyInfoGenerator implements InterfaceC922420a0D {
    public VideoViewHolderProducerParams LIZ;
    public VHPreviewContext LIZIZ;

    @Override // X.InterfaceC922420a0D
    public final void LIZIZ(Bundle bundle, Bundle extra) {
        Aweme aweme;
        Aweme aweme2;
        String string;
        String string2;
        C920120ZwV c920120ZwV;
        C920120ZwV c920120ZwV2;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(extra, "extra");
        final HashMap map = new HashMap();
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        c2401111IsM.LLLLLILLIL().LJFF();
        NearbyStateMobHelper nearbyStateMobHelper = NearbyStateMobHelper.LIZ;
        VideoViewHolderProducerParams videoViewHolderProducerParams = this.LIZ;
        VHPreviewContext vHPreviewContext = null;
        if (videoViewHolderProducerParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParam");
            videoViewHolderProducerParams = null;
        }
        String str = videoViewHolderProducerParams.LJIIIIZZ;
        String string3 = extra.getString("enter_method");
        VHPreviewContext vHPreviewContext2 = this.LIZIZ;
        if (vHPreviewContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVHContext");
            vHPreviewContext2 = null;
        }
        if ((vHPreviewContext2 instanceof C920120ZwV) && (c920120ZwV2 = (C920120ZwV) vHPreviewContext2) != null) {
            aweme = c920120ZwV2.x2;
        } else {
            aweme = null;
        }
        nearbyStateMobHelper.LJIIIZ(aweme, str, string3, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.feed.viewholder.generator.DetailNearbyInfoGenerator$generateInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                String key = str2;
                Intrinsics.checkNotNullParameter(key, "key");
                map.put(key, str3);
                return Unit.INSTANCE;
            }
        });
        c2401111IsM.LLLLLILLIL().LJFF();
        VideoViewHolderProducerParams videoViewHolderProducerParams2 = this.LIZ;
        if (videoViewHolderProducerParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParam");
            videoViewHolderProducerParams2 = null;
        }
        String str2 = videoViewHolderProducerParams2.LJIIIIZZ;
        String string4 = extra.getString("enter_method");
        VHPreviewContext vHPreviewContext3 = this.LIZIZ;
        if (vHPreviewContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVHContext");
            vHPreviewContext3 = null;
        }
        if ((vHPreviewContext3 instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContext3) != null) {
            aweme2 = c920120ZwV.x2;
        } else {
            aweme2 = null;
        }
        nearbyStateMobHelper.LJII(aweme2, str2, string4, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.feed.viewholder.generator.DetailNearbyInfoGenerator$generateInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str3, String str4) {
                String key = str3;
                Intrinsics.checkNotNullParameter(key, "key");
                map.put(key, str4);
                return Unit.INSTANCE;
            }
        });
        C909400ZfD.LIZIZ(bundle, map);
        c2401111IsM.LLLLLILLIL().LJFF();
        VideoViewHolderProducerParams videoViewHolderProducerParams3 = this.LIZ;
        if (videoViewHolderProducerParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParam");
            videoViewHolderProducerParams3 = null;
        }
        String str3 = videoViewHolderProducerParams3.LJIIIIZZ;
        VHPreviewContext vHPreviewContext4 = this.LIZIZ;
        if (vHPreviewContext4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVHContext");
            vHPreviewContext4 = null;
        }
        Long l = vHPreviewContext4.b;
        String str4 = "";
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        nearbyStateMobHelper.LJI(str3, string, new ALambdaS938S0100000_1(extra, 12));
        c2401111IsM.LLLLLILLIL().LJFF();
        VideoViewHolderProducerParams videoViewHolderProducerParams4 = this.LIZ;
        if (videoViewHolderProducerParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParam");
            videoViewHolderProducerParams4 = null;
        }
        String str5 = videoViewHolderProducerParams4.LJIIIIZZ;
        VHPreviewContext vHPreviewContext5 = this.LIZIZ;
        if (vHPreviewContext5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVHContext");
        } else {
            vHPreviewContext = vHPreviewContext5;
        }
        Long l2 = vHPreviewContext.b;
        if (l2 != null && (string2 = l2.toString()) != null) {
            str4 = string2;
        }
        nearbyStateMobHelper.LJ(str5, str4, new ALambdaS938S0100000_1(extra, 13));
    }

    @Override // X.InterfaceC922420a0D
    public final InterfaceC922420a0D LIZ(VideoViewHolderProducerParams param, VHPreviewContext vhContext, Context context) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = param;
        this.LIZIZ = vhContext;
        return this;
    }
}
