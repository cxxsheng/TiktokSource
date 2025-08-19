package com.ss.android.ugc.aweme.im.group.impl.business.create.entrance;

import X.AbstractC1838200xpH;
import X.InterfaceC1838970xqW;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes31.dex */
public final class CreateGroupShareEntrance extends EnterRelationEntrance {
    public final boolean attachToRoot;
    public final ChatEnterParams chatEnterParams;
    public final Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> createGroupCallback;
    public final CreateGroupParams createGroupParams;
    public boolean enableFragmentHeightConstants;
    public boolean enableLargeMode;
    public boolean enableMsgListHeadViewLarge;
    public boolean isContactSelectShortViewHolderOpt;

    public final boolean getAttachToRoot() {
        return this.attachToRoot;
    }

    public final ChatEnterParams getChatEnterParams() {
        return this.chatEnterParams;
    }

    public final Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> getCreateGroupCallback() {
        return this.createGroupCallback;
    }

    public final CreateGroupParams getCreateGroupParams() {
        return this.createGroupParams;
    }

    public CreateGroupShareEntrance() {
        this(null, null, null, true, null);
    }

    public static float LIZ() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        float f = platformAbility.getFont().getFontMode().LIZ;
        if (f > platformAbility.getFont().LIZLLL()) {
            return platformAbility.getFont().LJ();
        }
        if (f > platformAbility.getFont().LJIILLIIL()) {
            return platformAbility.getFont().LIZLLL();
        }
        return platformAbility.getFont().LJIILLIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f9  */
    @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View getContentView(android.content.Context r18, X.InterfaceC1838970xqW r19) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.CreateGroupShareEntrance.getContentView(android.content.Context, X.0xqW):android.view.View");
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    public void clickEntrance(Context context, View view, InterfaceC1838970xqW interfaceC1838970xqW) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.clickEntrance(context, view, interfaceC1838970xqW);
        if (!this.attachToRoot) {
            openCreateGroupPanel(context, view, interfaceC1838970xqW);
        }
    }

    public static void LIZIZ(View view, Number number, Number number2) {
        if (number != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, number.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        if (number2 != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, number2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ae A[PHI: r12
      0x01ae: PHI (r12v1 java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>) = 
      (r12v0 java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>)
      (r12v11 java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>)
     binds: [B:74:0x01aa, B:27:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openCreateGroupPanel(final android.content.Context r32, android.view.View r33, final X.InterfaceC1838970xqW r34) {
        /*
            Method dump skipped, instructions count: 1098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.CreateGroupShareEntrance.openCreateGroupPanel(android.content.Context, android.view.View, X.0xqW):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CreateGroupShareEntrance(CreateGroupParams createGroupParams, Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2, ChatEnterParams chatEnterParams, boolean z, Map<String, String> map) {
        super(map, null);
        this.createGroupParams = createGroupParams;
        this.createGroupCallback = function2;
        this.chatEnterParams = chatEnterParams;
        this.attachToRoot = z;
    }
}
