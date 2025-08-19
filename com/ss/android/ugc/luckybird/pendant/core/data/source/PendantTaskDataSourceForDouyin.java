package com.ss.android.ugc.luckybird.pendant.core.data.source;

import X.C1133850fVE;
import X.C1134360fW3;
import X.C1135790fYM;
import X.C1137170faa;
import X.C1137290fam;
import X.InterfaceC1134140fVh;
import X.InterfaceC1137420faz;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.campaign.api.coin.fusion.FusionCoinAdapterBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantTaskDataSourceForDouyin implements InterfaceC1137420faz {
    public static final /* synthetic */ int LIZIZ = 0;
    public final InterfaceC1134140fVh<Object, Object> LIZ;

    public PendantTaskDataSourceForDouyin(C1133850fVE originDataAdapter) {
        Intrinsics.checkNotNullParameter(originDataAdapter, "originDataAdapter");
        this.LIZ = originDataAdapter;
    }

    @Override // X.InterfaceC1137420faz
    public final void LIZ(String str, Function1<? super C1137290fam, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1135790fYM.LIZIZ.requestPendantData(new ALambdaS498S0200000_25(this, (PendantTaskDataSourceForDouyin) callback, (Function1<? super C1137290fam, Unit>) 72));
    }

    @Override // X.InterfaceC1137420faz
    public final void updatePendantData(Object obj, Function1<? super C1137290fam, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1135790fYM.LIZIZ.updatePendantData(obj, new ALambdaS498S0200000_25(this, (PendantTaskDataSourceForDouyin) callback, (Function1<? super C1137290fam, Unit>) 73));
    }

    @Override // X.InterfaceC1137420faz
    public final void LIZIZ(JsonObject requestInfo, final Function1<? super C1137290fam, Unit> callback) {
        final boolean asBoolean;
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JsonElement jsonElement = requestInfo.get("is_slide_video_task");
        final boolean asBoolean2 = false;
        if (jsonElement != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = false;
        }
        JsonElement jsonElement2 = requestInfo.get("is_slide_request");
        if (jsonElement2 != null) {
            asBoolean2 = jsonElement2.getAsBoolean();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData, isSlideAndVideoTask=");
        sb.append(asBoolean);
        sb.append(", isSlideRequest");
        sb.append(asBoolean2);
        C1137170faa.LIZ(4, "PendantTaskDataSourceForDouyin", StringBuilderCache.release(sb));
        C1135790fYM.LIZIZ.doneTask(asBoolean2, new Function1<FusionCoinAdapterBean, Unit>() { // from class: com.ss.android.ugc.luckybird.pendant.core.data.source.PendantTaskDataSourceForDouyin$postData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FusionCoinAdapterBean fusionCoinAdapterBean) {
                String str;
                FusionCoinAdapterBean fusionCoinAdapterBean2 = fusionCoinAdapterBean;
                if (fusionCoinAdapterBean2 != null) {
                    PendantTaskDataSourceForDouyin pendantTaskDataSourceForDouyin = this.this$0;
                    boolean z = asBoolean2;
                    boolean z2 = asBoolean;
                    Function1<C1137290fam, Unit> function1 = callback;
                    if (z) {
                        str = "swipe_up";
                    } else {
                        str = "done_read";
                    }
                    pendantTaskDataSourceForDouyin.LIZJ(fusionCoinAdapterBean2, str, Boolean.valueOf(z2), function1);
                } else {
                    C1134360fW3 c1134360fW3 = C1134360fW3.LIZ;
                    C1134360fW3.LIZJ();
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.campaign.api.coin.fusion.FusionCoinAdapterBean r16, java.lang.String r17, java.lang.Boolean r18, kotlin.jvm.functions.Function1<? super X.C1137290fam, kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.data.source.PendantTaskDataSourceForDouyin.LIZJ(com.ss.android.ugc.campaign.api.coin.fusion.FusionCoinAdapterBean, java.lang.String, java.lang.Boolean, kotlin.jvm.functions.Function1):void");
    }
}
