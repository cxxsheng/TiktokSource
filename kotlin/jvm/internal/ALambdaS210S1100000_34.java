package kotlin.jvm.internal;

import X.C1707880uR5;
import X.C1719030uj4;
import X.C1721920unj;
import X.C1728220uxt;
import X.C1745020vOz;
import X.C1754050vdY;
import X.C375840Ehf;
import X.InterfaceC1749530vWG;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.IMRecentUseEmojiUnifySetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.snapshot.SnapActionBarOp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.InputSilentBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupSpeakPermissionManageActivity;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS210S1100000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static final Object invoke$5(ALambdaS210S1100000_34 aLambdaS210S1100000_34) {
        return super/*android.app.Activity*/.getSystemService(aLambdaS210S1100000_34.s0);
    }

    public static final Object invoke$6(ALambdaS210S1100000_34 aLambdaS210S1100000_34) {
        return super/*android.app.Activity*/.getSystemService(aLambdaS210S1100000_34.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS210S1100000_34 aLambdaS210S1100000_34) {
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        String str = aLambdaS210S1100000_34.s0;
        String strLJIIJJI = GsonUtil.LJIIJJI((List) aLambdaS210S1100000_34.l1);
        Keva keva = c1754050vdYLJ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snap_action_bar_data_");
        sb.append(str);
        keva.storeString(StringBuilderCache.release(sb), strLJIIJJI);
        SnapActionBarOp.b.remove(aLambdaS210S1100000_34.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS210S1100000_34 aLambdaS210S1100000_34) {
        ((GroupInputUI) aLambdaS210S1100000_34.l1).addMentionText(AtCollectionType.MentionLabelAll, aLambdaS210S1100000_34.s0, MapsKt__MapsKt.mutableMapOf(new Pair("key_enter_method", "new_year_wish")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS210S1100000_34 aLambdaS210S1100000_34) {
        DmtTextView dmtTextView = ((InputSilentBarUI) aLambdaS210S1100000_34.l1).inputSilentTv;
        if (dmtTextView != null) {
            dmtTextView.setText(aLambdaS210S1100000_34.s0);
        }
        View view = ((InputSilentBarUI) aLambdaS210S1100000_34.l1).inputSilentLayout;
        if (view != null) {
            C1707880uR5.LJFF(view);
        }
        ((InputSilentBarUI) aLambdaS210S1100000_34.l1).getPanelApi().resetPanel(0, "silent", true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS210S1100000_34 aLambdaS210S1100000_34) {
        if (C1719030uj4.LIZLLL(((InputPanelUI) aLambdaS210S1100000_34.l1).mSessionInfo)) {
            UIUtils.displayToast((Context) ((InputPanelUI) aLambdaS210S1100000_34.l1).getInjectionAware().get(Context.class, null), R.string.__res_0x7f113eae);
        } else {
            InputPanelUI inputPanelUI = (InputPanelUI) aLambdaS210S1100000_34.l1;
            inputPanelUI.showSearchEmojiPanel(false, aLambdaS210S1100000_34.s0, "from_search_tab", C1728220uxt.LIZJ(inputPanelUI, 14));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS210S1100000_34 aLambdaS210S1100000_34) {
        ConcurrentHashSet concurrentHashSet = (ConcurrentHashSet) ((ConcurrentHashMap) GroupMemberTagManager.LIZJ.getValue()).get(aLambdaS210S1100000_34.s0);
        if (concurrentHashSet != null) {
            C375840Ehf c375840Ehf = (C375840Ehf) aLambdaS210S1100000_34.l1;
            Iterator it = concurrentHashSet.iterator();
            while (it.hasNext()) {
                ((InterfaceC1749530vWG) it.next()).LIZLLL(c375840Ehf);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS210S1100000_34 aLambdaS210S1100000_34) {
        int editTextLength;
        String str = aLambdaS210S1100000_34.s0;
        if (str != null && !TextUtils.isEmpty(str)) {
            if (((Number) IMRecentUseEmojiUnifySetting.LIZ.getValue()).intValue() == 1) {
                EmojiServiceProxy.get().getSmallService().addEmojiUsage(aLambdaS210S1100000_34.s0);
            }
            int length = aLambdaS210S1100000_34.s0.length();
            if (ImInputDrawerExp.LIZ(Integer.valueOf(((InputPanelUI) aLambdaS210S1100000_34.l1).mSessionInfo.getChatType()))) {
                Editable editText = ((InputPanelUI) aLambdaS210S1100000_34.l1).getInputDrawerApi().getEditText();
                if (editText != null) {
                    editTextLength = editText.length();
                } else {
                    editTextLength = 0;
                }
            } else {
                editTextLength = ((InputPanelUI) aLambdaS210S1100000_34.l1).getInputApi().getEditTextLength();
            }
            if (length + editTextLength > Constants.LIZIZ) {
                C1745020vOz.LIZIZ((Context) ((InputPanelUI) aLambdaS210S1100000_34.l1).getInjectionAware().get(Context.class, null), R.string.__res_0x7f11442a, 0, 12);
            } else {
                InputPanelUI inputPanelUI = (InputPanelUI) aLambdaS210S1100000_34.l1;
                if (inputPanelUI.curPanelType == -1) {
                    inputPanelUI.switchPanel(-2, "inputEmoji", false);
                }
                if (ImInputDrawerExp.LIZ(Integer.valueOf(((InputPanelUI) aLambdaS210S1100000_34.l1).mSessionInfo.getChatType()))) {
                    ((InputPanelUI) aLambdaS210S1100000_34.l1).getInputDrawerApi().addEmojiText(aLambdaS210S1100000_34.s0);
                } else {
                    ((InputPanelUI) aLambdaS210S1100000_34.l1).getInputApi().addEmojiText(aLambdaS210S1100000_34.s0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS210S1100000_34(InputSilentBarUI inputSilentBarUI, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = inputSilentBarUI;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS210S1100000_34(String str, C375840Ehf c375840Ehf, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c375840Ehf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS210S1100000_34(String str, String str2, List<C1721920unj> list) {
        super(0);
        this.$t = list;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS210S1100000_34(String str, InputPanelUI inputPanelUI, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = inputPanelUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS210S1100000_34(GroupSpeakPermissionManageActivity groupSpeakPermissionManageActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupSpeakPermissionManageActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS210S1100000_34(BaseChatProfileActivity baseChatProfileActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseChatProfileActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS210S1100000_34(GroupInputUI groupInputUI, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupInputUI;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS210S1100000_34(InputPanelUI inputPanelUI, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = inputPanelUI;
        this.s0 = str;
    }
}
