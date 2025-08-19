package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.C0FQ7;
import X.C1723450uqC;
import X.C1754620veT;
import X.C391300FFt;
import X.C398730FdU;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsWordsResponse;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class GroupSetManagerBlock extends CommonSettingTextBlock<GroupSetManagerBlock> {
    public GroupSettingsWordsResponse A;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        this.A = ((C398730FdU) this.z.getValue()).b.getValue();
        LJJJ();
        ((C398730FdU) this.z.getValue()).b.observe(this, new C391300FFt(new ALambdaS892S0100000_8(this, 201)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJ() {
        int iIntValue;
        Integer numLJJLIIIJLJLI;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        final Ref.IntRef intRef = new Ref.IntRef();
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        int iLJJIJIIJI = GroupConfigsManager.LJJIJIIJI(conversationLJII);
        intRef.element = iLJJIJIIJI;
        if (iLJJIJIIJI == -1) {
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "the adminLimit from server config is -1");
            GroupSettingsWordsResponse groupSettingsWordsResponse = this.A;
            if (groupSettingsWordsResponse != null && (numLJJLIIIJLJLI = groupSettingsWordsResponse.LJJLIIIJLJLI()) != null) {
                iIntValue = numLJJLIIIJLJLI.intValue();
            } else {
                iIntValue = 3;
            }
            intRef.element = iIntValue;
        }
        ConversationExtKt.LLLFZ(conversationLJII, "adminLimit", String.valueOf(intRef.element), null);
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.f3733t);
        conversationModelImplLIZ.LJIJJ().LLJJJIL(conversationModelImplLIZ.LIZIZ, new IRequestListener<List<? extends Member>>() { // from class: X.0FFs
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<? extends Member> list) {
                ArrayList arrayList;
                int size;
                int size2;
                String strRelease;
                int size3;
                List<? extends Member> list2 = list;
                if (list2 != null) {
                    arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (((Member) obj).getRole() != GroupRole.OWNER.getValue()) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                DuxTextView duxTextViewLJJIL = this.a.LJJIL();
                if (duxTextViewLJJIL != null) {
                    if (arrayList != null) {
                        size = arrayList.size();
                    } else {
                        size = 0;
                    }
                    if (size > intRef.element) {
                        if (arrayList != null) {
                            size3 = arrayList.size();
                        } else {
                            size3 = 0;
                        }
                        strRelease = String.valueOf(size3);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        if (arrayList != null) {
                            size2 = arrayList.size();
                        } else {
                            size2 = 0;
                        }
                        sb.append(size2);
                        sb.append('/');
                        sb.append(intRef.element);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    duxTextViewLJJIL.setText(strRelease);
                }
                DuxTextView duxTextViewLJJIL2 = this.a.LJJIL();
                if (duxTextViewLJJIL2 != null) {
                    duxTextViewLJJIL2.setVisibility(0);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIZ() {
        /*
            r11 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r11.f3733t
            com.bytedance.im.core.model.Conversation r9 = r1.LJII(r0)
            java.lang.String r8 = "enter_from"
            r7 = 1
            r6 = 0
            if (r9 == 0) goto L2a
            int r0 = r9.getMemberCount()
            if (r0 > r7) goto L95
            com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LIZ
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJJIJ(r9)
            if (r0 == 0) goto L95
            android.content.Context r2 = r11.LJJI()
            r1 = 2131837901(0x7f1143cd, float:1.930901E38)
            r0 = 12
            X.C1745020vOz.LJII(r2, r1, r6, r0)
        L2a:
            r0 = 4
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "group_management_page"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r8, r0)
            r2[r6] = r0
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJLZIJ(r9)
            java.lang.String r0 = "group_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r7] = r0
            java.lang.String r1 = r11.f3733t
            java.lang.String r0 = "conversation_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r2[r0] = r1
            if (r9 == 0) goto L93
            com.bytedance.im.core.model.Member r0 = r9.getMember()
            if (r0 == 0) goto L93
            int r0 = r0.getRole()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L5c:
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.OWNER
            int r1 = r0.getValue()
            if (r3 == 0) goto L7f
            int r0 = r3.intValue()
            if (r0 != r1) goto L7f
            java.lang.String r1 = "owner"
        L6c:
            java.lang.String r0 = "user_role"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r2[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.String r0 = "click_set_group_admin"
            X.C1866710yZG.LJFF(r0, r1)
            return
        L7f:
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.MANAGER
            int r1 = r0.getValue()
            if (r3 == 0) goto L90
            int r0 = r3.intValue()
            if (r0 != r1) goto L90
            java.lang.String r1 = "admin"
            goto L6c
        L90:
            java.lang.String r1 = ""
            goto L6c
        L93:
            r3 = 0
            goto L5c
        L95:
            X.0FSp r0 = r11.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.fragment.app.FragmentManager r10 = r0.LIZIZ()
            X.0xfd r0 = r11.LJIILLIIL()
            java.lang.String r2 = "fragment_container"
            int r5 = r0.LIZIZ(r2, r6)
            java.lang.String r4 = "group_manager_detail_fragment"
            if (r10 == 0) goto Lb2
            androidx.fragment.app.Fragment r3 = r10.findFragmentByTag(r4)
            if (r3 != 0) goto Lcc
        Lb2:
            com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerDetailNewFragment r3 = new com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerDetailNewFragment
            r3.<init>()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r0 = "conversation"
            r1.putSerializable(r0, r9)
            r1.putInt(r2, r5)
            java.lang.String r0 = "group_settings"
            r1.putString(r8, r0)
            r3.setArguments(r1)
        Lcc:
            boolean r0 = r3.isAdded()
            if (r0 == 0) goto Lfa
            if (r10 == 0) goto L2a
            androidx.fragment.app.FragmentTransaction r0 = r10.beginTransaction()
            if (r0 == 0) goto Le0
            r0.remove(r3)
            r0.commit()
        Le0:
            androidx.fragment.app.FragmentTransaction r2 = r10.beginTransaction()
            if (r2 == 0) goto L2a
            r1 = 2130772407(0x7f0101b7, float:1.7147932E38)
            r0 = 2130772408(0x7f0101b8, float:1.7147934E38)
            r2.setCustomAnimations(r1, r6, r6, r0)
            r2.add(r5, r3, r4)
            r2.addToBackStack(r4)
            r2.commit()
            goto L2a
        Lfa:
            if (r10 == 0) goto L2a
            goto Le0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupSetManagerBlock.LJJIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSetManagerBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 205));
    }
}
