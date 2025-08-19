package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.C1755170vfM;
import X.C398880Fdj;
import X.InterfaceC398910Fdm;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.GroupChatBlockWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SelectGroupCanSearchDialog extends BottomSheetDialogFragment {
    public GroupChatBlockWrapper blockManager;
    public String conversationId;

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        GroupChatBlockWrapper groupChatBlockWrapper = this.blockManager;
        if (groupChatBlockWrapper != null) {
            groupChatBlockWrapper.LIZJ();
        }
    }

    private final void initBlockTree(final Map<String, String> map) {
        String string;
        String str = this.conversationId;
        if (str != null) {
            C398880Fdj c398880Fdj = new C398880Fdj();
            c398880Fdj.LIZIZ = this;
            c398880Fdj.LIZJ = str;
            c398880Fdj.LJ = new C1755170vfM();
            c398880Fdj.LIZLLL = new InterfaceC398910Fdm<C1755170vfM>(map) { // from class: X.0Fdk
                public final Map<String, String> LIZ;

                {
                    Intrinsics.checkNotNullParameter(map, "subTitleMap");
                    this.LIZ = map;
                }

                @Override // X.InterfaceC398910Fdm
                public final void LIZ(C1755170vfM rootBlock) {
                    Intrinsics.checkNotNullParameter(rootBlock, "rootBlock");
                    C1755200vfP c1755200vfPLJJJI = rootBlock.LJJJI();
                    String str2 = this.LIZ.get("a:cannot_search_by_keywords");
                    if (str2 != null) {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI, new C398550FdC(new C0FQ7(str2, null, 0, 62)));
                    }
                    String str3 = this.LIZ.get("a:cannot_search_by_group_number");
                    if (str3 != null) {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI, new C398950Fdq(new C0FQ7(str3, null, 0, 62)));
                    }
                }
            };
            c398880Fdj.LIZJ(GroupChatBlockWrapper.FROM.PROFILE);
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("enter_from")) == null) {
                string = "";
            }
            c398880Fdj.LIZIZ("enter_from", string);
            this.blockManager = c398880Fdj.LIZ();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        String string2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string3 = null;
        if (arguments != null) {
            string = arguments.getString("conversation_id");
        } else {
            string = null;
        }
        this.conversationId = string;
        Pair[] pairArr = new Pair[2];
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("a:cannot_search_by_keywords");
        } else {
            string2 = null;
        }
        pairArr[0] = TuplesKt.to("a:cannot_search_by_keywords", string2);
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string3 = arguments3.getString("a:cannot_search_by_group_number");
        }
        pairArr[1] = TuplesKt.to("a:cannot_search_by_group_number", string3);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupSearchWholeBlock SelectGroupCanSearchDialog conversationId");
        sb.append(this.conversationId);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        initBlockTree(mapMutableMapOf);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jqf);
        GroupChatBlockWrapper groupChatBlockWrapper = this.blockManager;
        if (groupChatBlockWrapper != null) {
            Intrinsics.checkNotNull(viewGroup);
            View viewLIZIZ = groupChatBlockWrapper.LIZIZ(viewGroup);
            if (viewLIZIZ != null) {
                viewLIZIZ.setVisibility(0);
                viewGroup.addView(viewLIZIZ);
            }
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundColor(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1789, viewGroup, false);
    }
}
