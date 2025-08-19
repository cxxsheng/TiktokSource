package kotlin.jvm.internal;

import X.C12X6;
import X.C19650511ng;
import X.C19699011vV;
import X.C19699211vX;
import X.C19700211vh;
import X.C19701911vy;
import X.C19806712Us;
import X.InterfaceC1162204Zt;
import android.content.res.Resources;
import android.os.Bundle;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardDisplayInfo;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceRequestType;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.cjpay.hostimpl.container.CJLiveDummyActivity;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.user_export_api.ExportResult;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public class ALambdaS66S1300000_39 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS66S1300000_39 aLambdaS66S1300000_39, Object obj) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        C19701911vy c19701911vy = (C19701911vy) obj;
        if (c19701911vy == null) {
            ((Function2) aLambdaS66S1300000_39.l2).invoke(10005, "进房接口无数据返回");
        } else {
            C19699211vX c19699211vX = (C19699211vX) aLambdaS66S1300000_39.l1;
            String str = aLambdaS66S1300000_39.s0;
            Function2 function2 = (Function2) aLambdaS66S1300000_39.l3;
            RoomContext.g1.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", "", "DEFAULT");
            if (roomContextLIZIZ != null && (interfaceC1162204ZtHl1 = roomContextLIZIZ.hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(Boolean.valueOf(c19701911vy.LIZLLL));
            }
            c19699211vX.el1().setValue(Boolean.valueOf(c19701911vy.LIZLLL));
            if (!c19701911vy.LIZLLL) {
                function2.invoke(null, Boolean.FALSE);
            } else {
                GameIntroduceCardItem gameIntroduceCardItemLIZIZ = C19699011vV.LIZIZ(c19701911vy, IntroduceRequestType.MANUAL.getType());
                gameIntroduceCardItemLIZIZ.setRoomID(str);
                IntroduceCardDisplayInfo introduceCardDisplayInfo = c19701911vy.LJ;
                if (introduceCardDisplayInfo != null) {
                    C19700211vh.LIZ(introduceCardDisplayInfo, "", ILiveRoomControllerProvider.ProviderSource.DEFAULT);
                }
                function2.invoke(gameIntroduceCardItemLIZIZ, Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS66S1300000_39 aLambdaS66S1300000_39, Object obj) throws Resources.NotFoundException {
        if (!((Boolean) obj).booleanValue()) {
            super/*com.ss.android.ugc.aweme.live.LiveDummyActivity*/.onCreate((Bundle) aLambdaS66S1300000_39.l1);
        } else {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Bundle extras = ((CJLiveDummyActivity) aLambdaS66S1300000_39.l2).getIntent().getExtras();
            if (extras != null) {
                CJLiveDummyActivity cJLiveDummyActivity = (CJLiveDummyActivity) aLambdaS66S1300000_39.l2;
                String str = aLambdaS66S1300000_39.s0;
                extras.putString("original_scheme", CJSchemaExtensionKt.LIZ(cJLiveDummyActivity.c, "cj_popup_session_id", string));
                extras.putString("origin_scheme", CJSchemaExtensionKt.LIZ(str, "cj_popup_session_id", string));
            } else {
                extras = null;
            }
            ((CJLiveDummyActivity) aLambdaS66S1300000_39.l2).getIntent().replaceExtras(extras);
            super/*com.ss.android.ugc.aweme.live.LiveDummyActivity*/.onCreate((Bundle) aLambdaS66S1300000_39.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS66S1300000_39 aLambdaS66S1300000_39, Object obj) {
        boolean z;
        C12X6 res = (C12X6) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        HashMap map = new HashMap();
        String str = aLambdaS66S1300000_39.s0;
        map.put(Scene.SCENE_SERVICE, "playlist");
        map.put("gd_label", str);
        GuideUseLunaUtils.LJJI(res, map, (C19806712Us) aLambdaS66S1300000_39.l3);
        ExportResult exportResult = res.LIZIZ;
        ExportResult exportResult2 = ExportResult.SUCCEED;
        Function1 function1 = (Function1) aLambdaS66S1300000_39.l2;
        boolean z2 = true;
        if (function1 != null) {
            if (exportResult == exportResult2) {
                z = true;
            } else {
                z = false;
            }
            function1.invoke(Boolean.valueOf(z));
        }
        Function1 function12 = (Function1) aLambdaS66S1300000_39.l1;
        if (function12 != null) {
            if (res.LIZIZ != exportResult2) {
                z2 = false;
            }
            function12.invoke(Boolean.valueOf(z2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS66S1300000_39(C19806712Us c19806712Us, C19806712Us c19806712Us2, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, String str) {
        super(1);
        this.$t = str;
        this.l3 = c19806712Us;
        this.l2 = c19806712Us2;
        this.l1 = function1;
        this.s0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S1300000_39(CJLiveDummyActivity cJLiveDummyActivity, CJLiveDummyActivity cJLiveDummyActivity2, Bundle bundle, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = cJLiveDummyActivity;
        this.l3 = cJLiveDummyActivity2;
        this.l1 = bundle;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS66S1300000_39(Function2 function2, Function2<? super Integer, ? super String, Unit> function22, C19699211vX c19699211vX, String str, Function2<? super GameIntroduceCardItem, ? super Boolean, Unit> function23) {
        super(1);
        this.$t = function23;
        this.l2 = function2;
        this.l1 = function22;
        this.s0 = c19699211vX;
        this.l3 = str;
    }
}
