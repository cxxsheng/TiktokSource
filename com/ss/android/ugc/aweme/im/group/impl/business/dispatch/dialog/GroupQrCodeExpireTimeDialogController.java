package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog;

import X.AbstractC399120Fe7;
import X.C08QH;
import X.C08QJ;
import X.C1745020vOz;
import X.C1745330vPU;
import X.C420230GTa;
import android.content.Context;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupQrCodeExpireTimeDialogController;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupQrCodeExpireTimeDialogController extends AbstractC399120Fe7 {
    public final Context LIZLLL;
    public final String LJ;
    public final Function2<Integer, Long, Unit> LJFF;
    public final String LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public boolean LJIIIZ;
    public final Lazy LJIIJ;

    @Override // X.AbstractC399120Fe7
    public final String LIZLLL() {
        String string = this.LIZLLL.getString(R.string.__res_0x7f1141c9);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC399120Fe7
    public final int LIZ() {
        Conversation conversationLIZIZ;
        List list = (List) this.LJIIJ.getValue();
        ConversationModelImpl conversationModelImpl = this.LIZJ;
        if (conversationModelImpl != null) {
            conversationLIZIZ = conversationModelImpl.LIZIZ();
        } else {
            conversationLIZIZ = null;
        }
        return list.indexOf(Integer.valueOf(ConversationExtKt.LJJJLIIL(conversationLIZIZ)));
    }

    @Override // X.AbstractC399120Fe7
    public final List<C08QJ> LIZIZ() {
        String string;
        List list = (List) this.LJIIJ.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue < 0) {
                string = this.LIZLLL.getString(R.string.__res_0x7f114617);
            } else {
                string = this.LIZLLL.getString(R.string.__res_0x7f113f01, C420230GTa.LIZ(iIntValue));
            }
            Intrinsics.checkNotNull(string);
            arrayList.add(new C08QJ(string));
        }
        return arrayList;
    }

    @Override // X.AbstractC399120Fe7
    public final boolean LIZJ(int i) {
        Conversation conversationLIZIZ;
        int iIntValue = ((Number) ((List) this.LJIIJ.getValue()).get(i)).intValue();
        if (!this.LJIIIZ) {
            ConversationModelImpl conversationModelImpl = this.LIZJ;
            Conversation conversationLIZIZ2 = null;
            if (conversationModelImpl != null) {
                conversationLIZIZ = conversationModelImpl.LIZIZ();
            } else {
                conversationLIZIZ = null;
            }
            if (iIntValue != ConversationExtKt.LJJJLIIL(conversationLIZIZ)) {
                ConversationModelImpl conversationModelImpl2 = this.LIZJ;
                if (conversationModelImpl2 != null) {
                    conversationLIZIZ2 = conversationModelImpl2.LIZIZ();
                }
                if (ConversationExtKt.LJJJLIIL(conversationLIZIZ2) < 0 && iIntValue > 0) {
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LIZLLL);
                    duxAlertDialogBuilder.title(R.string.__res_0x7f1141cc);
                    duxAlertDialogBuilder.message(R.string.__res_0x7f1141cb);
                    duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f113bee, new ALambdaS945S0100000_8(this, 42));
                    duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f1141ca, new ALambdaS198S0101000_8(this, iIntValue, 37));
                    duxAlertDialogBuilder.cancelable(false);
                    duxAlertDialogBuilder.show();
                    return true;
                }
                LJ(iIntValue);
            }
        }
        return false;
    }

    public final void LJ(final int i) {
        Conversation conversationLIZIZ;
        String str;
        Conversation conversationLIZIZ2;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (!NetworkUtils.isNetworkAvailable(this.LIZLLL)) {
            C08QH c08qh = this.LIZIZ;
            if (c08qh != null) {
                c08qh.setChecked(LIZ());
            }
            C1745020vOz.LJII(this.LIZLLL, R.string.__res_0x7f113c2e, 0, 12);
            IMModuleTag iMModuleTag = IMModuleTag.QRCODE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJI);
            sb.append(" network not available");
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        this.LJIIIZ = true;
        C08QH c08qh2 = this.LIZIZ;
        if (c08qh2 != null) {
            c08qh2.enableClick(false);
        }
        ConversationModelImpl conversationModelImpl = this.LIZJ;
        if (conversationModelImpl != null) {
            conversationLIZIZ = conversationModelImpl.LIZIZ();
        } else {
            conversationLIZIZ = null;
        }
        if (conversationLIZIZ != null && (coreInfo = conversationLIZIZ.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:group_qrcode_version");
        } else {
            str = null;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis() + C1745330vPU.LIZ().LIZ();
        IMModuleTag iMModuleTag2 = IMModuleTag.QRCODE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJI);
        sb2.append(" updating group(");
        sb2.append(this.LIZ);
        sb2.append(") qrcode expire time from [time=");
        ConversationModelImpl conversationModelImpl2 = this.LIZJ;
        if (conversationModelImpl2 != null) {
            conversationLIZIZ2 = conversationModelImpl2.LIZIZ();
        } else {
            conversationLIZIZ2 = null;
        }
        sb2.append(ConversationExtKt.LJJJLIIL(conversationLIZIZ2));
        sb2.append(", version=");
        sb2.append(str);
        sb2.append("] to [time=");
        sb2.append(i);
        sb2.append(", version=");
        sb2.append(jCurrentTimeMillis);
        sb2.append(']');
        IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        ConversationModelImpl conversationModelImpl3 = this.LIZJ;
        if (conversationModelImpl3 != null) {
            conversationModelImpl3.LJIILJJIL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("a:group_qrcode_expire_hours", String.valueOf(i)), TuplesKt.to("a:group_qrcode_version", String.valueOf(jCurrentTimeMillis))), new IRequestListener<Conversation>() { // from class: X.0Fe9
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Conversation conversationLIZIZ3;
                    ConversationCoreInfo coreInfo2;
                    C1745020vOz.LJII(this.a.LIZLLL, R.string.__res_0x7f113c2e, 0, 12);
                    GroupQrCodeExpireTimeDialogController groupQrCodeExpireTimeDialogController = this.a;
                    C08QH c08qh3 = groupQrCodeExpireTimeDialogController.LIZIZ;
                    if (c08qh3 != null) {
                        c08qh3.setChecked(groupQrCodeExpireTimeDialogController.LIZ());
                    }
                    C08QH c08qh4 = this.a.LIZIZ;
                    if (c08qh4 != null) {
                        c08qh4.enableClick(true);
                    }
                    this.a.LJIIIZ = false;
                    IMModuleTag iMModuleTag3 = IMModuleTag.QRCODE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.a.LJI);
                    sb3.append(" update group(");
                    sb3.append(this.a.LIZ);
                    sb3.append('-');
                    ConversationModelImpl conversationModelImpl4 = this.a.LIZJ;
                    String name = null;
                    if (conversationModelImpl4 != null && (conversationLIZIZ3 = conversationModelImpl4.LIZIZ()) != null && (coreInfo2 = conversationLIZIZ3.getCoreInfo()) != null) {
                        name = coreInfo2.getName();
                    }
                    sb3.append(name);
                    sb3.append(") qrcode expire time failed: ");
                    sb3.append(iMError);
                    IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    Function2<Integer, Long, Unit> function2 = this.a.LJFF;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(i), Long.valueOf(jCurrentTimeMillis));
                    }
                    C08QH c08qh3 = this.a.LIZIZ;
                    if (c08qh3 != null) {
                        c08qh3.dismissAllowingStateLoss();
                    }
                    C08QH c08qh4 = this.a.LIZIZ;
                    if (c08qh4 != null) {
                        c08qh4.enableClick(true);
                    }
                    GroupQrCodeExpireTimeDialogController groupQrCodeExpireTimeDialogController = this.a;
                    groupQrCodeExpireTimeDialogController.LJIIIZ = false;
                    String str2 = C1848800y6N.LIZ;
                    String str3 = groupQrCodeExpireTimeDialogController.LIZ;
                    String str4 = groupQrCodeExpireTimeDialogController.LJ;
                    int i2 = i;
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("conversation_id", str3);
                    c1849320y7D.LJJIFFI("enter_from", str4);
                    c1849320y7D.LJIL(i2, "validation_period");
                    C1866710yZG.LJFF("set_group_qrcode_validation_period", c1849320y7D.builder());
                    IMModuleTag iMModuleTag3 = IMModuleTag.QRCODE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.a.LJI);
                    sb3.append(" update group(");
                    sb3.append(this.a.LIZ);
                    sb3.append(") qrcode expire time success");
                    IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupQrCodeExpireTimeDialogController(Context context, String convId, String enterFrom, Function2<? super Integer, ? super Long, Unit> function2) {
        super(convId);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZLLL = context;
        this.LJ = enterFrom;
        this.LJFF = function2;
        this.LJI = "GroupQrCodeExpireTimeDialogController";
        this.LJII = 168;
        this.LJIIIIZZ = -1;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 175));
    }
}
