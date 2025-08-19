package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker;

import X.C0LUB;
import X.C0LUG;
import X.C0MQE;
import X.C0MQR;
import X.C0MR6;
import X.C0MR9;
import X.C1723450uqC;
import X.C1748790vV4;
import X.C1841170xu4;
import X.C1841790xv4;
import X.C1842120xvb;
import X.C1843580xxx;
import X.C1843620xy1;
import X.C572400MQh;
import X.C572480MQp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.bd.im.model.group.tag.TagItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.DisplayTagSettingSource;
import com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupMemberCustomizedTagPickerLauncher extends C1841170xu4 {
    public final String d;
    public final TagItem e;

    @Override // X.C1841170xu4
    public final C1843580xxx LJIJ() {
        return null;
    }

    @Override // X.C1841170xu4
    public final C1843620xy1 LJIJJ() {
        return null;
    }

    @Override // X.C1841170xu4, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1841170xu4
    public final C0MR9 LJIIJJI() {
        return new TagApplicationCellRender(this.d);
    }

    @Override // X.C1841170xu4
    public final C0MQR LJIILL() {
        return new DefaultHeadRender() { // from class: X.0MQT
            @Override // com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender, X.C0MQR
            public final Map<String, C0MQN> LJ(List<C1842120xvb> modelList) {
                Intrinsics.checkNotNullParameter(modelList, "modelList");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (C1842120xvb c1842120xvb : modelList) {
                    if (!linkedHashMap.containsKey(c1842120xvb.LIZIZ)) {
                        String str = c1842120xvb.LIZIZ;
                        linkedHashMap.put(str, new C0MQN(str, str, (C0MQP) null, 12));
                    }
                }
                return linkedHashMap;
            }
        };
    }

    @Override // X.C1841170xu4
    public final C0MR6 LJIILJJIL() {
        C0MR6 c0mr6 = new C0MR6();
        c0mr6.LIZ = false;
        return c0mr6;
    }

    @Override // X.C1841170xu4
    public final C1841790xv4 LJIILIIL() {
        C1841790xv4 c1841790xv4 = new C1841790xv4();
        C572480MQp c572480MQp = new C572480MQp();
        c572480MQp.LIZIZ = AFLambdaS426S0000000_13.get$arr$(36);
        c1841790xv4.LIZ = c572480MQp;
        return c1841790xv4;
    }

    @Override // X.C1841170xu4
    public final Map<String, String> LJIILLIIL() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page", "GroupMemberCustomizedTagPickerLauncher"));
    }

    @Override // X.C1841170xu4
    public final C0MQE LJIIZILJ() {
        return new C0MQE(CollectionsKt__CollectionsJVMKt.listOf(new C572400MQh("", CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(new GroupMemberCustomizedTagDataSource(this.d), null, null, new C0LUB<TagApplication, C1842120xvb>() { // from class: X.0xvX
            @Override // X.C0LUB
            public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZJ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZ(C0LUJ c0luj, TagApplication tagApplication, Continuation<? super C1842120xvb> continuation) {
                TagApplication tagApplication2 = tagApplication;
                String applicationId = tagApplication2.getApplicationId();
                String str = "";
                if (applicationId == null) {
                    applicationId = "";
                }
                String headId = tagApplication2.getHeadId();
                if (headId == null) {
                    headId = "";
                }
                UrlModel urlModel = new UrlModel();
                ArrayList arrayList = new ArrayList();
                String iconUrl = tagApplication2.getIconUrl();
                if (iconUrl != null) {
                    str = iconUrl;
                }
                arrayList.add(str);
                urlModel.setUrlList(arrayList);
                return new C1842120xvb(applicationId, headId, tagApplication2, new C1842150xve(urlModel, new C1838640xpz(Boxing.boxFloat(UExKt.dp(10)), null, 2), tagApplication2.getName(), (String) null, (C1838600xpv) null, 56), 112);
            }
        }, 0, 0, 118)), null, null, 12)), null, 14);
    }

    @Override // X.C1841170xu4
    public final void onCreate() {
        String tagKey;
        String str;
        String str2;
        super.onCreate();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.d);
        DisplayTagSetting displayTagSettingLJJIJIL = ConversationExtKt.LJJIJIL(conversationLJII, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT));
        String str3 = this.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TagItem tagItem = this.e;
        if (tagItem != null) {
            tagKey = tagItem.getTagKey();
        } else {
            tagKey = null;
        }
        linkedHashMap.putAll(C1748790vV4.LIZIZ(conversationLJII, tagKey, "", this.e));
        String customizedId = displayTagSettingLJJIJIL.getCustomizedId();
        if (customizedId != null && customizedId.length() != 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("need_double_check", str);
        if (this.e == null) {
            str2 = "choice_show";
        } else {
            str2 = "delete_show";
        }
        linkedHashMap.put("action_type", str2);
        C1748790vV4.LIZ(str3, linkedHashMap);
    }

    public GroupMemberCustomizedTagPickerLauncher(String conversationId, TagItem tagItem) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.d = conversationId;
        this.e = tagItem;
    }
}
