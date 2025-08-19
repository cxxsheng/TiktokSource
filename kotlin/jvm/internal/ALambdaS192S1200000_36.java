package kotlin.jvm.internal;

import X.AbstractC1838200xpH;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1832160xfX;
import X.C1836410xmO;
import X.C1838210xpI;
import X.C1839430xrG;
import X.C20433414qf;
import android.content.DialogInterface;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.CreateGroupShareEntrance;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes31.dex */
public class ALambdaS192S1200000_36 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS192S1200000_36 aLambdaS192S1200000_36, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        C1832160xfX c1832160xfX = (C1832160xfX) aLambdaS192S1200000_36.l2;
        Conversation conversation = (Conversation) aLambdaS192S1200000_36.l1;
        c1832160xfX.getClass();
        C1832160xfX.LIZ(conversation, "click_detail");
        C1726060uuP.LIZJ(aLambdaS192S1200000_36.s0, "group_upgrade_illegal_information", "smart_router");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS192S1200000_36 aLambdaS192S1200000_36, Object obj, Object obj2) {
        Object obj3;
        String identifier;
        CreateGroupParams createGroupParams;
        String str;
        Map<String, String> mobExt;
        C1839430xrG c1839430xrG;
        CreateGroupParams createGroupParams2;
        Map<String, String> mobTechnicalExt;
        SharePackage sharePackage;
        SharePackage sharePackage2;
        SharePackage sharePackage3;
        Bundle extras;
        AbstractC1838200xpH status = (AbstractC1838200xpH) obj;
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) obj2;
        Intrinsics.checkNotNullParameter(status, "status");
        Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> createGroupCallback = ((CreateGroupShareEntrance) aLambdaS192S1200000_36.l2).getCreateGroupCallback();
        if (createGroupCallback != null) {
            createGroupCallback.invoke(status, bottomSheetDialog);
        }
        if (status instanceof C1838210xpI) {
            ContactParams contactParams = (ContactParams) aLambdaS192S1200000_36.l1;
            String identifier2 = null;
            if (contactParams != null && (sharePackage3 = contactParams.LJIIZILJ) != null && (extras = sharePackage3.getExtras()) != null) {
                obj3 = extras.get("function_type");
            } else {
                obj3 = null;
            }
            if (!(obj3 instanceof String)) {
                obj3 = null;
            }
            if (Intrinsics.areEqual(obj3, "group")) {
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                ContactParams contactParams2 = (ContactParams) aLambdaS192S1200000_36.l1;
                if (contactParams2 != null && (sharePackage2 = contactParams2.LJIIZILJ) != null) {
                    identifier = sharePackage2.getIdentifier();
                } else {
                    identifier = null;
                }
                String strLJJJJ = ConversationExtKt.LJJJJ(c20433414qfLIZ.LJII(identifier));
                C1836410xmO c1836410xmO = C1836410xmO.LIZIZ;
                ContactParams contactParams3 = (ContactParams) aLambdaS192S1200000_36.l1;
                if (contactParams3 != null && (sharePackage = contactParams3.LJIIZILJ) != null) {
                    identifier2 = sharePackage.getIdentifier();
                }
                ContactParams contactParams4 = (ContactParams) aLambdaS192S1200000_36.l1;
                if ((contactParams4 == null || (c1839430xrG = contactParams4.LJIILL) == null || (createGroupParams2 = c1839430xrG.LIZIZ) == null || (mobTechnicalExt = createGroupParams2.getMobTechnicalExt()) == null || (str = mobTechnicalExt.get("enter_from")) == null) && (((createGroupParams = ((CreateGroupShareEntrance) aLambdaS192S1200000_36.l2).getCreateGroupParams()) == null || (mobExt = createGroupParams.getMobExt()) == null || (str = mobExt.get("enter_from")) == null) && (str = aLambdaS192S1200000_36.s0) == null)) {
                    str = "";
                }
                status.getClass();
                Integer num = C1838210xpI.LJ;
                Integer num2 = C1838210xpI.LIZLLL;
                c1836410xmO.getClass();
                C1836410xmO.LIZIZ(num, identifier2, num2, strLJJJJ, str, "private_message", "send_message_fail_create_group_fail");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS192S1200000_36(CreateGroupShareEntrance createGroupShareEntrance, ContactParams contactParams, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = createGroupShareEntrance;
        this.l1 = contactParams;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS192S1200000_36(C1832160xfX c1832160xfX, Conversation conversation, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = c1832160xfX;
        this.l1 = conversation;
        this.s0 = str;
    }
}
