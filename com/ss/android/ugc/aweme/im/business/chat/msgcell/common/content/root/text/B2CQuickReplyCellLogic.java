package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I3;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C558280LoF;
import com.bytedance.im.core.model.Conversation;
import com.common.utils.UExKt;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS225S0300000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public final class B2CQuickReplyCellLogic extends AbsCellLogic<B2cQuickReplyState, B2CQuickReplyCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [T, X.05I3] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, X.05I3] */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, X.05I3] */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, X.05I3] */
    private final boolean updateButton() {
        ArrayList arrayList;
        String conversationId;
        JsonObject jsonObjectLJ;
        JsonArray asJsonArray;
        String extValue = getCurrentMessage().getExtValue("a:b2c_im:binding_button_info");
        if (extValue == null || extValue.length() <= 0) {
            return false;
        }
        if (extValue != null && (jsonObjectLJ = UExKt.LJ(extValue)) != null && (asJsonArray = jsonObjectLJ.getAsJsonArray(MiPushMessage.KEY_CONTENT)) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getAsString());
            }
        } else {
            arrayList = null;
        }
        int iIntValue = ((Number) AbB2cQuickReplyButtonGroupExpr.LIZ.getValue()).intValue();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Conversation conversation = getConversation();
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        boolean zLJFF = C558280LoF.LJFF(conversationId);
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                objectRef.element = null;
                booleanRef.element = false;
            } else {
                if (zLJFF) {
                    objectRef.element = new C05I3(R.color.transparent, R.color.ConstTextInverse, UExKt.LIZIZ(1), R.color.__res_0x7f060097, arrayList);
                } else {
                    objectRef.element = new C05I3(R.color.transparent, R.color.TextPrimary, UExKt.LIZIZ(1), R.color.__res_0x7f0600f2, arrayList);
                }
                booleanRef.element = true;
            }
        } else {
            if (zLJFF) {
                objectRef.element = new C05I3(R.color.__res_0x7f060116, R.color.__res_0x7f060103, 0, R.color.transparent, arrayList);
            } else {
                objectRef.element = new C05I3(R.color.__res_0x7f060116, R.color.__res_0x7f060103, 0, R.color.transparent, arrayList);
            }
            booleanRef.element = true;
        }
        setState(new ALambdaS225S0300000_2(booleanRef, (Ref.BooleanRef) objectRef, (Ref.ObjectRef<C05I3>) this, (B2CQuickReplyCellLogic) 7));
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public B2CQuickReplyCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        if (((B2cQuickReplyState) getStateReference().LIZ).getCanShow()) {
            updateButton();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Object obj;
        Object obj2;
        ImBulletViewContent imBulletViewContent;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        if (!isSelfMessage()) {
            int i2 = i + 1;
            while (true) {
                if (i2 < visitor.getCount()) {
                    CellInteract cellInteractVisit = visitor.visit(i2);
                    i2++;
                    if (cellInteractVisit != null) {
                        C0MXR<?> c0mxr = cellInteractVisit.b;
                        Object obj3 = null;
                        if (c0mxr != null) {
                            obj = c0mxr.LIZIZ;
                        } else {
                            obj = null;
                        }
                        if (obj instanceof SystemContent) {
                            continue;
                        } else {
                            if (c0mxr != null) {
                                obj2 = c0mxr.LIZIZ;
                            } else {
                                obj2 = null;
                            }
                            if (obj2 instanceof GroupNoticeContent) {
                                continue;
                            } else {
                                if (c0mxr != null) {
                                    obj3 = c0mxr.LIZIZ;
                                }
                                if (!(obj3 instanceof ImBulletViewContent) || (imBulletViewContent = (ImBulletViewContent) obj3) == null || !Intrinsics.areEqual(imBulletViewContent.isSystemType(), Boolean.TRUE)) {
                                    break;
                                }
                            }
                        }
                    }
                } else if (updateButton()) {
                    return;
                }
            }
        }
        setState(AFLambdaS354S0000000_2.get$arr$(136));
    }
}
