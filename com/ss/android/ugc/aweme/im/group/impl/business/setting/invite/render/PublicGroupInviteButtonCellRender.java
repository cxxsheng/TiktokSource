package com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render;

import X.AbstractC1749860vWn;
import X.C0MQ6;
import X.C1740710vI2;
import X.C1748700vUv;
import X.C1749020vVR;
import X.C1749050vVU;
import X.C1749970vWy;
import X.C1838580xpt;
import X.C1842120xvb;
import X.C1843510xxq;
import X.C817760Vvn;
import X.InterfaceC1838040xp1;
import X.InterfaceC1838610xpw;
import X.InterfaceC1838620xpx;
import X.InterfaceC555920LkR;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupInviteStateSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender;
import com.ss.android.ugc.aweme.im.picker.ChangeType;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PublicGroupInviteButtonCellRender extends AbstractC1749860vWn {
    public final String LIZLLL;
    public final Set<String> LJ;
    public List<String> LJFF;
    public final C1749970vWy LJI;
    public final C1749020vVR LJII;
    public final Map<String, C1838580xpt> LJIIIIZZ;

    /* loaded from: classes13.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class ButtonType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ ButtonType[] $VALUES;
            public static final ButtonType ALREADY_INVITED;
            public static final ButtonType ALREADY_JOINED;
            public static final ButtonType INVITE;
            public static final ButtonType REQUESTING;
            public final String value;

            public static EnumEntries<ButtonType> getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }

            public static ButtonType[] values() {
                return (ButtonType[]) $VALUES.clone();
            }

            static {
                ButtonType buttonType = new ButtonType("INVITE", 0, "INVITE");
                INVITE = buttonType;
                ButtonType buttonType2 = new ButtonType("REQUESTING", 1, "REQUESTING");
                REQUESTING = buttonType2;
                ButtonType buttonType3 = new ButtonType("ALREADY_INVITED", 2, "ALREADY_INVITED");
                ALREADY_INVITED = buttonType3;
                ButtonType buttonType4 = new ButtonType("ALREADY_JOINED", 3, "ALREADY_JOINED");
                ALREADY_JOINED = buttonType4;
                ButtonType[] buttonTypeArr = {buttonType, buttonType2, buttonType3, buttonType4};
                $VALUES = buttonTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(buttonTypeArr);
            }

            public static ButtonType valueOf(String str) {
                return (ButtonType) Enum.valueOf(ButtonType.class, str);
            }

            public ButtonType(String str, int i, String str2) {
                this.value = str2;
            }
        }
    }

    @Override // X.C0MRD
    public final InterfaceC1838610xpw LIZIZ() {
        return this.LJI;
    }

    @Override // X.AbstractC1749860vWn, X.C0MRD
    public final InterfaceC1838620xpx LJ() {
        return this.LJII;
    }

    @Override // X.AbstractC549530La8
    public final Map<String, C1838580xpt> LJIIL() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC549530La8
    public final String LJIILIIL(C1842120xvb model) {
        IMContact iMContact;
        Intrinsics.checkNotNullParameter(model, "model");
        List<String> list = this.LJFF;
        if (list != null) {
            Object obj = model.LIZJ;
            String singleId = null;
            if ((obj instanceof IMContact) && (iMContact = (IMContact) obj) != null) {
                singleId = iMContact.getSingleId();
            }
            if (CollectionsKt___CollectionsKt.contains(list, singleId)) {
                return Companion.ButtonType.ALREADY_JOINED.getValue();
            }
        }
        return Companion.ButtonType.INVITE.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0vWy] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0vVR] */
    public PublicGroupInviteButtonCellRender(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZLLL = conversationId;
        this.LJ = new LinkedHashSet();
        this.LJI = new C1843510xxq() { // from class: X.0vWy
            @Override // X.C1843510xxq, X.InterfaceC1838610xpw
            public final InterfaceC1749950vWw LIZLLL() {
                final PublicGroupInviteButtonCellRender publicGroupInviteButtonCellRender = this.LIZJ;
                return new InterfaceC1749950vWw() { // from class: X.0vWx
                    @Override // X.InterfaceC1749950vWw
                    public final C1749150vVe LIZIZ(C1842120xvb model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        return new C1749150vVe(true);
                    }

                    @Override // X.InterfaceC1749950vWw
                    public final void LIZ(View view, C1842120xvb model) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(model, "model");
                        publicGroupInviteButtonCellRender.LJIIJ(view, model);
                    }
                };
            }

            {
                super(false);
            }
        };
        this.LJII = new C1749050vVU() { // from class: X.0vVR
            @Override // X.C1749050vVU, X.InterfaceC1838620xpx
            public final List<C1749060vVV> LIZLLL(C1842120xvb model) {
                Intrinsics.checkNotNullParameter(model, "model");
                Object obj = model.LIZJ;
                ArrayList arrayList = null;
                if (!(obj instanceof RecommendFans.IMUserWithTag)) {
                    return null;
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans.IMUserWithTag");
                List<C0FED> tagInfoNew = ((RecommendFans.IMUserWithTag) obj).getTagInfoNew();
                if (tagInfoNew != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tagInfoNew, 10));
                    Iterator<T> it = tagInfoNew.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C1749060vVV(1, it.next()));
                    }
                }
                return arrayList;
            }

            @Override // X.C1749050vVU, X.InterfaceC1838620xpx
            public final View LJ(Context context, C1749060vVV tag, C1842120xvb model) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(model, "model");
                return new C042U(context);
            }

            @Override // X.C1749050vVU, X.InterfaceC1838620xpx
            public final void LJFF(View tagView, C1749060vVV tagData, C1842120xvb model) {
                Intrinsics.checkNotNullParameter(tagView, "tagView");
                Intrinsics.checkNotNullParameter(tagData, "tagData");
                Intrinsics.checkNotNullParameter(model, "model");
                Object obj = tagData.LIZIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans.TagInfoNew");
                ((TextView) tagView).setText(((C0FED) obj).LIZ());
            }
        };
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Companion.ButtonType buttonType = Companion.ButtonType.INVITE;
        String value = buttonType.getValue();
        String value2 = buttonType.getValue();
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114698);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        linkedHashMap.put(value, new C1838580xpt(value2, strLJFF, null, null, true, 108));
        Companion.ButtonType buttonType2 = Companion.ButtonType.REQUESTING;
        String value3 = buttonType2.getValue();
        String value4 = buttonType2.getValue();
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1146a0);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        linkedHashMap.put(value3, new C1838580xpt(value4, strLJFF2, null, null, false, 108));
        String value5 = Companion.ButtonType.ALREADY_INVITED.getValue();
        String value6 = buttonType2.getValue();
        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f1146a0);
        Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
        linkedHashMap.put(value5, new C1838580xpt(value6, strLJFF3, null, null, false, 108));
        String value7 = Companion.ButtonType.ALREADY_JOINED.getValue();
        String value8 = buttonType2.getValue();
        String alreadyInGroup = ImGroupInviteStateSetting.LIZ().getAlreadyInGroup();
        if (alreadyInGroup == null) {
            alreadyInGroup = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b3c);
            Intrinsics.checkNotNullExpressionValue(alreadyInGroup, "getString(...)");
        }
        linkedHashMap.put(value7, new C1838580xpt(value8, alreadyInGroup, Integer.valueOf(R.color.__res_0x7f060198), Integer.valueOf(R.drawable.im_bg_always_transparent), false, 96));
        this.LJIIIIZZ = linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    @Override // X.C0MR9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender$onBeforeLoadData$1
            if (r0 == 0) goto L78
            r4 = r6
            com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender$onBeforeLoadData$1 r4 = (com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender$onBeforeLoadData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L78
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L55
            if (r0 != r2) goto L81
            java.lang.Object r3 = r4.L$0
            com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender r3 = (com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender) r3
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            java.util.List r1 = (java.util.List) r1
            java.util.List<java.lang.String> r0 = r3.LJFF
            if (r0 == 0) goto L31
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
        L31:
            if (r1 == 0) goto L7e
            java.util.Iterator r2 = r1.iterator()
        L37:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            java.util.List<java.lang.String> r1 = r3.LJFF
            if (r1 == 0) goto L37
            java.lang.String r0 = r0.getSingleId()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.add(r0)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            goto L37
        L55:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.List<java.lang.String> r0 = r5.LJFF
            if (r0 == 0) goto L5f
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.LJFF = r0
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager r0 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LIZ
            java.lang.String r1 = r5.LIZLLL
            r4.L$0 = r5
            r4.label = r2
            r0 = 0
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LJIILJJIL(r1, r0, r4)
            if (r1 != r3) goto L76
            return r3
        L76:
            r3 = r5
            goto L26
        L78:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender$onBeforeLoadData$1 r4 = new com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender$onBeforeLoadData$1
            r4.<init>(r5, r6)
            goto L12
        L7e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L81:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender.LJIIIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0MR9
    public final void LJIIJ(View view, C1842120xvb model) {
        String uidS;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Object obj = model.LIZJ;
        if (!(obj instanceof IMContact)) {
            obj = null;
        }
        IMContact iMContact = (IMContact) obj;
        if (iMContact != null && (uidS = iMContact.getUidS()) != null) {
            C1748700vUv.LIZ.LJII(uidS, null, null, false, null, null, "chat");
        }
    }

    public static void LJIILL(Context context, IMContact imContact) {
        String str;
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "chat_setting");
        bundle.putString("enter_method", "click_invite_group_member_snack_bar");
        bundle.putString("postscript_type", "invite_group_member");
        IImShareService shareService = IMInternalProxy.get().getShareService();
        List<? extends IMContact> listListOf = CollectionsKt__CollectionsJVMKt.listOf(imContact);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        String snackBarContent = ImGroupInviteStateSetting.LIZ().getSnackBarContent();
        if (snackBarContent == null) {
            snackBarContent = "";
        }
        if (!IMExtensionsKt.isNonNullOrEmpty(snackBarContent)) {
            str = "";
        } else {
            str = String.format(snackBarContent, Arrays.copyOf(new Object[]{IMSecurityUtils.LIZ(imContact)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        String snackBarRightText = ImGroupInviteStateSetting.LIZ().getSnackBarRightText();
        if (snackBarRightText == null) {
            snackBarRightText = "";
        }
        shareService.LJJLJ(context, listListOf, new FloatingTipsParams(null, null, null, str, snackBarRightText, null, 39), bundle, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0137  */
    @Override // X.AbstractC549530La8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(android.view.View r12, final X.C1842120xvb r13) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteButtonCellRender.LJIILJJIL(android.view.View, X.0xvb):void");
    }

    public final void LJIILLIIL(C1842120xvb c1842120xvb, IMContact iMContact, Companion.ButtonType buttonType, String str) {
        InterfaceC555920LkR interfaceC555920LkRLIZ;
        this.LJ.remove(iMContact.getSingleId());
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null) {
            c1842120xvb.LJI = buttonType.getValue();
            interfaceC555920LkRLIZ.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(new C0MQ6(c1842120xvb, str, ChangeType.BUTTON_STATE)));
        }
    }
}
