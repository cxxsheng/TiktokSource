package kotlin.jvm.internal;

import X.C1752420vav;
import X.C1754050vdY;
import X.InterfaceC1754380ve5;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMActiveStatusLocalStoreOpt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS12S0202000_34 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0202000_34 aLambdaS12S0202000_34, Object obj) {
        Object objCreateFailure;
        C1752420vav bindEmojiV2 = (C1752420vav) obj;
        Intrinsics.checkNotNullParameter(bindEmojiV2, "$this$bindEmojiV2");
        bindEmojiV2.LIZ = (RemoteImageView) ((View) aLambdaS12S0202000_34.l1);
        int i = aLambdaS12S0202000_34.i2;
        Emoji emoji = (Emoji) aLambdaS12S0202000_34.l0;
        try {
            objCreateFailure = Integer.valueOf(i * (emoji.getWidth() / emoji.getHeight()));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.achievefriendavatar.SayHelloCellUI$onBindState$2$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Integer numValueOf = Integer.valueOf(aLambdaS12S0202000_34.i2);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = numValueOf;
        }
        bindEmojiV2.LIZIZ = (Integer) objCreateFailure;
        bindEmojiV2.LIZJ = Integer.valueOf(aLambdaS12S0202000_34.i3);
        bindEmojiV2.LJFF = ((Emoji) aLambdaS12S0202000_34.l0).getStaticUrl();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0202000_34 aLambdaS12S0202000_34, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.status_code == 0) {
            InterfaceC1754380ve5 interfaceC1754380ve5 = (InterfaceC1754380ve5) aLambdaS12S0202000_34.l0;
            if (interfaceC1754380ve5 != null) {
                interfaceC1754380ve5.postSuccess();
            }
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            int i = aLambdaS12S0202000_34.i3;
            int i2 = aLambdaS12S0202000_34.i2;
            List<String> list = (List) aLambdaS12S0202000_34.l1;
            if (IMActiveStatusLocalStoreOpt.LIZ() && C1754050vdY.LJ().LIZ.getInt("key_active_setting_option", 0) != i2) {
                C1754050vdY.LJ().LIZ.storeInt("key_active_setting_option", i2);
            }
            if (IMActiveStatusLocalStoreOpt.LIZ() && i2 == 3) {
                if (i == 1) {
                    if (list != null) {
                        List<String> listLJJII = C1754050vdY.LJ().LJJII();
                        if (listLJJII == null) {
                            C1754050vdY.LJ().LJLJI(list);
                        } else {
                            listLJJII.addAll(list);
                            C1754050vdY.LJ().LJLJI(listLJJII);
                        }
                    }
                } else {
                    C1754050vdY.LJ().LJLJI(list);
                }
            }
            if (IMActiveStatusLocalStoreOpt.LIZ() && i2 == 2) {
                C1754050vdY.LJ().LJLILLLLZI(list);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the request Error msg: ");
            sb.append(baseResponse.status_msg);
            IMLog.i(StringBuilderCache.release(sb));
            InterfaceC1754380ve5 interfaceC1754380ve52 = (InterfaceC1754380ve5) aLambdaS12S0202000_34.l0;
            if (interfaceC1754380ve52 != null) {
                interfaceC1754380ve52.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S0202000_34(InterfaceC1754380ve5 interfaceC1754380ve5, InterfaceC1754380ve5 interfaceC1754380ve52, int i, int i2, List<String> list) {
        super(1);
        this.$t = list;
        this.l0 = interfaceC1754380ve5;
        this.i3 = interfaceC1754380ve52;
        this.i2 = i;
        this.l1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0202000_34(View view, int i, int i2, Emoji emoji, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = view;
        this.i2 = i;
        this.i3 = i2;
        this.l0 = emoji;
    }
}
