package kotlin.jvm.internal;

import X.AbstractC1587520rIx;
import X.AnonymousClass0701;
import X.C0ADP;
import X.C1587850rJU;
import X.C1590160rND;
import X.C1590270rNO;
import X.C1603590ris;
import X.C1608130rqC;
import X.C1608230rqM;
import X.C1647670sry;
import X.C1651080sxT;
import X.C268590AXu;
import X.C269390AaM;
import X.C269410AaO;
import X.C269430AaQ;
import X.InterfaceC1577450r2i;
import X.InterfaceC1590150rNC;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.BottomToolbarViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.AudienceMoreShareGuider;
import com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.CompositeImagePreviewDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.LikeEggPSTopView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepicker.LikeEggImagePickerDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.SuffixText;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.SingleEmitter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes27.dex */
public class ALambdaS348S0300000_32 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS348S0300000_32 aLambdaS348S0300000_32, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        AudienceMoreShareGuider audienceMoreShareGuider = (AudienceMoreShareGuider) aLambdaS348S0300000_32.l2;
        View view = (View) aLambdaS348S0300000_32.l1;
        audienceMoreShareGuider.getClass();
        AudienceMoreShareGuider.LIZ(iIntValue, view);
        AudienceMoreShareGuider audienceMoreShareGuider2 = (AudienceMoreShareGuider) aLambdaS348S0300000_32.l2;
        View view2 = (View) aLambdaS348S0300000_32.l0;
        audienceMoreShareGuider2.getClass();
        AudienceMoreShareGuider.LIZ(255 - iIntValue, view2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0sxT, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS348S0300000_32 aLambdaS348S0300000_32, Object obj, Object obj2) {
        ?? EmptyList;
        List<IGiftExtraWrapper> giftExtras;
        C0ADP c0adp = (C0ADP) obj2;
        Intrinsics.checkNotNullParameter((List) obj, "<unused var>");
        GiftExtraRepo giftExtraRepo = (GiftExtraRepo) aLambdaS348S0300000_32.l2;
        List<Long> list = (List) aLambdaS348S0300000_32.l1;
        C1647670sry c1647670sry = GiftExtraRepo.r;
        giftExtraRepo.LJIL(list, c0adp, "");
        SingleEmitter singleEmitter = (SingleEmitter) aLambdaS348S0300000_32.l0;
        ?? c1651080sxT = new C1651080sxT();
        if (c0adp != null && (giftExtras = c0adp.getGiftExtras()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(giftExtras, 10));
            Iterator it = giftExtras.iterator();
            while (it.hasNext()) {
                EmptyList.add(((IGiftExtraWrapper) it.next()).getDecoded());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c1651080sxT.LIZ(EmptyList);
        singleEmitter.onSuccess(c1651080sxT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS348S0300000_32 aLambdaS348S0300000_32, Object obj, Object obj2) {
        AbstractC1587520rIx<?> added = (AbstractC1587520rIx) obj;
        List<AbstractC1587520rIx<?>> list = (List) obj2;
        Intrinsics.checkNotNullParameter(added, "added");
        C1590160rND c1590160rND = (C1590160rND) aLambdaS348S0300000_32.l1;
        c1590160rND.getClass();
        Iterator<T> it = c1590160rND.LIZJ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1590150rNC) it.next()).LIZJ(added);
        }
        AbstractC1587520rIx message = (AbstractC1587520rIx) aLambdaS348S0300000_32.l0;
        PSMessageAction queueAction = ((C1590160rND) aLambdaS348S0300000_32.l1).LIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(queueAction, "queueAction");
        if (list != null) {
            C1590270rNO c1590270rNO = (C1590270rNO) aLambdaS348S0300000_32.l2;
            for (AbstractC1587520rIx<?> message2 : list) {
                c1590270rNO.getClass();
                c1590270rNO.b.size();
                Intrinsics.checkNotNullParameter(message2, "message");
                Iterator<T> it2 = c1590270rNO.d.LIZJ.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1590150rNC) it2.next()).LIZ(message2, 2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS348S0300000_32 aLambdaS348S0300000_32, Object obj, Object obj2) {
        IImageModel imageModel = (IImageModel) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        LikeEggPSTopView likeEggPSTopView = (LikeEggPSTopView) aLambdaS348S0300000_32.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saving template at index ");
        sb.append(iIntValue);
        sb.append(", template photo: ");
        sb.append(imageModel.getUrls());
        String strRelease = StringBuilderCache.release(sb);
        likeEggPSTopView.getClass();
        C1603590ris.LIZ(strRelease);
        C1608130rqC.LIZ((C268590AXu) aLambdaS348S0300000_32.l1, iIntValue, "template");
        TokenCert tokenCert = LikeEggHelper.LIZ;
        LikeEggHelper.LJ((Context) aLambdaS348S0300000_32.l0, imageModel, ((LikeEggPSTopView) aLambdaS348S0300000_32.l2).LJIILIIL);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage, com.bytedance.android.live.base.model.message.IBaseLiveMessage] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.bytedance.android.live.base.model.message.IText] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v2, types: [com.bytedance.android.live.base.model.message.IText] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS348S0300000_32 aLambdaS348S0300000_32, Object obj, Object obj2) {
        ?? displayText;
        ICommonMessageData baseMessage;
        SuffixText suffixText;
        ?? text;
        ?? EmptyList;
        ?? EmptyList2;
        AbstractC1587520rIx absTextMessage = (AbstractC1587520rIx) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(absTextMessage, "absTextMessage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update message success: ");
        sb.append(((C269390AaM) aLambdaS348S0300000_32.l1).LIZ);
        C269430AaQ.LIZ(StringBuilderCache.release(sb));
        ?? r1 = absTextMessage.LIZIZ;
        if (C1587850rJU.LIZ.getValue().booleanValue()) {
            absTextMessage.LJJIIZ = true;
        }
        if (r1 instanceof IMemberMessage) {
            displayText = ((IMemberMessage) r1).getMemberText();
        } else if (r1 != 0 && (baseMessage = r1.getBaseMessage()) != null) {
            displayText = baseMessage.getDisplayText();
        } else {
            displayText = 0;
        }
        if (displayText != 0) {
            List<ITextPiece> pieces = displayText.getPieces();
            if (pieces != null) {
                C269410AaO c269410AaO = (C269410AaO) aLambdaS348S0300000_32.l0;
                TextPiece textPiece = (TextPiece) aLambdaS348S0300000_32.l2;
                EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(pieces, 10));
                for (ITextPiece iTextPiece : pieces) {
                    if (Intrinsics.areEqual(iTextPiece.getSchemaKey(), c269410AaO.LIZIZ.LIZIZ.a)) {
                        iTextPiece = textPiece;
                    }
                    EmptyList2.add(iTextPiece);
                }
            } else {
                EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            displayText.setPieces(EmptyList2);
        }
        IPublicAreaCommon iPublicAreaCommonLJJ = absTextMessage.LJJ();
        if (iPublicAreaCommonLJJ != null && (suffixText = iPublicAreaCommonLJJ.getSuffixText()) != null && (text = suffixText.getText()) != 0) {
            List<ITextPiece> pieces2 = text.getPieces();
            if (pieces2 != null) {
                C269410AaO c269410AaO2 = (C269410AaO) aLambdaS348S0300000_32.l0;
                TextPiece textPiece2 = (TextPiece) aLambdaS348S0300000_32.l2;
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(pieces2, 10));
                for (ITextPiece iTextPiece2 : pieces2) {
                    if (Intrinsics.areEqual(iTextPiece2.getSchemaKey(), c269410AaO2.LIZIZ.LIZIZ.a)) {
                        iTextPiece2 = textPiece2;
                    }
                    EmptyList.add(iTextPiece2);
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            text.setPieces(EmptyList);
        }
        absTextMessage.LJJIIZI = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS348S0300000_32 aLambdaS348S0300000_32, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        Function0 dismissAction = (Function0) obj2;
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        LikeEggPSTopView likeEggPSTopView = (LikeEggPSTopView) aLambdaS348S0300000_32.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch photo picker with template ");
        sb.append(iIntValue);
        String strRelease = StringBuilderCache.release(sb);
        likeEggPSTopView.getClass();
        C1603590ris.LIZ(strRelease);
        C268590AXu msg = (C268590AXu) aLambdaS348S0300000_32.l1;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1608130rqC.LIZIZ("livesdk_vs_photo_defined_click", AnonymousClass0701.LJIIJ().LIZ(msg, iIntValue, ""));
        LikeEggPSTopView likeEggPSTopView2 = (LikeEggPSTopView) aLambdaS348S0300000_32.l2;
        Context context = (Context) aLambdaS348S0300000_32.l0;
        C268590AXu c268590AXu = (C268590AXu) aLambdaS348S0300000_32.l1;
        likeEggPSTopView2.getClass();
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (activityLIZLLL != null) {
            context = activityLIZLLL;
        }
        CompositeImagePreviewDialog compositeImagePreviewDialog = likeEggPSTopView2.LJIILL;
        if (compositeImagePreviewDialog != null) {
            compositeImagePreviewDialog.dismissDialog();
        }
        C1608230rqM c1608230rqM = CompositeImagePreviewDialog.Companion;
        DataCenter dataCenter = likeEggPSTopView2.LJIILIIL;
        c1608230rqM.getClass();
        likeEggPSTopView2.LJIILL = C1608230rqM.LIZ(context, c268590AXu, dataCenter);
        LikeEggImagePickerDialog.Companion companion = LikeEggImagePickerDialog.Companion;
        ALambdaS16S0401000_32 aLambdaS16S0401000_32 = new ALambdaS16S0401000_32(likeEggPSTopView2, (LikeEggPSTopView) dismissAction, (Function0<Unit>) iIntValue, (int) c268590AXu, (C268590AXu) context, (Context) 2);
        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(likeEggPSTopView2, 334);
        DataCenter dataCenter2 = likeEggPSTopView2.LJIILIIL;
        companion.getClass();
        LikeEggImagePickerDialog.Companion.LIZ(context, aLambdaS16S0401000_32, aLambdaS863S0100000_32, dataCenter2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0178  */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS348S0300000_32 r15, java.lang.Object r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS348S0300000_32.invoke$0(kotlin.jvm.internal.ALambdaS348S0300000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS348S0300000_32(LikeEggPSTopView likeEggPSTopView, C268590AXu c268590AXu, Context context, int i) {
        super(2);
        this.$t = i;
        this.l2 = likeEggPSTopView;
        this.l1 = c268590AXu;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS348S0300000_32(GiftExtraRepo giftExtraRepo, GiftExtraRepo giftExtraRepo2, List<Long> list, SingleEmitter<C1651080sxT> singleEmitter) {
        super(2);
        this.$t = singleEmitter;
        this.l2 = giftExtraRepo;
        this.l1 = giftExtraRepo2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS348S0300000_32(C269390AaM c269390AaM, C269410AaO c269410AaO, TextPiece textPiece, int i) {
        super(2);
        this.$t = i;
        this.l1 = c269390AaM;
        this.l0 = c269410AaO;
        this.l2 = textPiece;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS348S0300000_32(AudienceMoreShareGuider audienceMoreShareGuider, View view, View view2, int i) {
        super(2);
        this.$t = i;
        this.l2 = audienceMoreShareGuider;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS348S0300000_32(BottomToolbarViewModel bottomToolbarViewModel, InterfaceC1577450r2i interfaceC1577450r2i, IRoom iRoom, int i) {
        super(2);
        this.$t = i;
        this.l2 = bottomToolbarViewModel;
        this.l1 = interfaceC1577450r2i;
        this.l0 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS348S0300000_32(C1590160rND c1590160rND, C1590160rND c1590160rND2, AbstractC1587520rIx<?> abstractC1587520rIx, C1590270rNO c1590270rNO) {
        super(2);
        this.$t = c1590270rNO;
        this.l1 = c1590160rND;
        this.l0 = c1590160rND2;
        this.l2 = abstractC1587520rIx;
    }
}
