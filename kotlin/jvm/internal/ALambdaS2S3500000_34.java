package kotlin.jvm.internal;

import X.C1738940vFB;
import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.ugc.aweme.DuetData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ALambdaS2S3500000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public String s0;
    public String s1;
    public String s2;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S3500000_34 aLambdaS2S3500000_34, Object obj) {
        ((DuetData) aLambdaS2S3500000_34.l5).setMediaPath((String) obj);
        ((DuetData) aLambdaS2S3500000_34.l5).setType(0);
        C1738940vFB.LIZJ((Context) aLambdaS2S3500000_34.l3, aLambdaS2S3500000_34.s1, (SessionInfo) aLambdaS2S3500000_34.l6, (Message) aLambdaS2S3500000_34.l4, ((StoryPictureContent) ((Ref.ObjectRef) aLambdaS2S3500000_34.l7).element).effectInfo, (DuetData) aLambdaS2S3500000_34.l5, aLambdaS2S3500000_34.s0, aLambdaS2S3500000_34.s2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S3500000_34 aLambdaS2S3500000_34, Object obj) {
        ((DuetData) aLambdaS2S3500000_34.l5).setMediaPath((String) obj);
        ((DuetData) aLambdaS2S3500000_34.l5).setType(1);
        C1738940vFB.LIZJ((Context) aLambdaS2S3500000_34.l3, aLambdaS2S3500000_34.s1, (SessionInfo) aLambdaS2S3500000_34.l6, (Message) aLambdaS2S3500000_34.l4, ((StoryVideoContent) ((Ref.ObjectRef) aLambdaS2S3500000_34.l7).element).getEffectInfo(), (DuetData) aLambdaS2S3500000_34.l5, aLambdaS2S3500000_34.s0, aLambdaS2S3500000_34.s2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S3500000_34(DuetData duetData, DuetData duetData2, Context context, String str, SessionInfo sessionInfo, Message message, Ref.ObjectRef<BaseContent> objectRef, String str2, String str3) {
        super(1);
        this.$t = str3;
        this.l5 = duetData;
        this.l3 = duetData2;
        this.s1 = context;
        this.l6 = str;
        this.l4 = sessionInfo;
        this.l7 = message;
        this.s0 = objectRef;
        this.s2 = str2;
    }
}
