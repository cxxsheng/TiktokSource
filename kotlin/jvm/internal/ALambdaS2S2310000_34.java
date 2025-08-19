package kotlin.jvm.internal;

import X.C579200Mgt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI$jumpMentionInput$3$1;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI$jumpMentionInput$3$2;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes29.dex */
public class ALambdaS2S2310000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2310000_34 aLambdaS2S2310000_34, Object obj) {
        List imUserList = (List) obj;
        Intrinsics.checkNotNullParameter(imUserList, "imUserList");
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ((InputDrawerUI) aLambdaS2S2310000_34.l4), null, null, new InputDrawerUI$jumpMentionInput$3$1((InputDrawerUI) aLambdaS2S2310000_34.l4, (List) aLambdaS2S2310000_34.l2, aLambdaS2S2310000_34.z5, aLambdaS2S2310000_34.s1, aLambdaS2S2310000_34.s0, (Map) aLambdaS2S2310000_34.l3, imUserList, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2310000_34 aLambdaS2S2310000_34, Object obj) {
        List imUserList = (List) obj;
        Intrinsics.checkNotNullParameter(imUserList, "imUserList");
        int i = 0;
        ((InputUI) aLambdaS2S2310000_34.l4).switchInput(4, true, false);
        List list = (List) aLambdaS2S2310000_34.l2;
        String str = aLambdaS2S2310000_34.s0;
        Map map = (Map) aLambdaS2S2310000_34.l3;
        InputUI inputUI = (InputUI) aLambdaS2S2310000_34.l4;
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            Object obj2 = null;
            if (it.hasNext()) {
                Object next = it.next();
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str2 = (String) next;
                if (Intrinsics.areEqual(str, str2)) {
                    String str3 = (String) map.get(Integer.valueOf(i2));
                    Iterator it2 = imUserList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(((IMUser) next2).getUid(), str3)) {
                            obj2 = next2;
                            break;
                        }
                    }
                    IMUser iMUser = (IMUser) obj2;
                    if (iMUser == null) {
                        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getUserList but not found user, ");
                        sb.append(str3);
                        sb.append(", index=");
                        sb.append(i2);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        break;
                    }
                    String strLJII = C579200Mgt.LJII("input.content", iMUser, inputUI.getMSessionInfo().getConversationId());
                    String uid = iMUser.getUid();
                    SearchableEditText searchableEditTextM869getEditText = inputUI.m869getEditText();
                    if (searchableEditTextM869getEditText != null) {
                        if (strLJII == null) {
                            strLJII = "";
                        }
                        if (uid == null) {
                            uid = "";
                        }
                        RichEditText.LJFF(searchableEditTextM869getEditText, strLJII, uid);
                    }
                    i2++;
                } else {
                    SearchableEditText searchableEditTextM869getEditText2 = inputUI.m869getEditText();
                    if (searchableEditTextM869getEditText2 != null) {
                        searchableEditTextM869getEditText2.LIZJ(str2);
                    }
                }
                i = i3;
            } else if (aLambdaS2S2310000_34.z5) {
                BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ((InputUI) aLambdaS2S2310000_34.l4), null, null, new InputUI$jumpMentionInput$3$2(aLambdaS2S2310000_34.s1, (InputUI) aLambdaS2S2310000_34.l4, null), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S2310000_34(InputDrawerUI inputDrawerUI, InputDrawerUI inputDrawerUI2, List<String> list, boolean z, String str, String str2, Map<Integer, String> map) {
        super(1);
        this.$t = map;
        this.l4 = inputDrawerUI;
        this.l2 = inputDrawerUI2;
        this.z5 = list;
        this.s1 = z;
        this.s0 = str;
        this.l3 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S2310000_34(InputUI inputUI, InputUI<inputLogic> inputUI2, List<String> list, boolean z, String str, Map<Integer, String> map, String str2) {
        super(1);
        this.$t = str2;
        this.l4 = inputUI;
        this.l2 = inputUI2;
        this.z5 = list;
        this.s0 = z;
        this.l3 = str;
        this.s1 = map;
    }
}
