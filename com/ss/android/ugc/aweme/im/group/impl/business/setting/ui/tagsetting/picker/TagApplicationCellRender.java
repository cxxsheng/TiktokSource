package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker;

import X.AbstractC1749860vWn;
import X.C0K4F;
import X.C1740710vI2;
import X.C1748790vV4;
import X.C1749010vVQ;
import X.C1749050vVU;
import X.C1749200vVj;
import X.C1831510xeU;
import X.C1838580xpt;
import X.C1840270xsc;
import X.C1842120xvb;
import X.C817760Vvn;
import X.InterfaceC1749210vVk;
import X.InterfaceC1838040xp1;
import X.InterfaceC1838610xpw;
import X.InterfaceC1838620xpx;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.DisplayTagCategory;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.bd.im.model.group.tag.TagDisplayStyle;
import com.bd.im.model.group.tag.TagModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.group.api.exp.Config;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupMemberTagModuleContentConfigSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ImGroupSettingApi;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.model.GroupUpdateResponse;
import com.ss.android.ugc.aweme.im.picker.LOCATION;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication;
import com.ss.android.ugc.aweme.im.sdk.group.model.TagApplicationTips;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagView;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS349S0300000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS99S1300000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TagApplicationCellRender extends AbstractC1749860vWn {
    public final String LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final C1749010vVQ LJI;
    public final C1749200vVj LJII;
    public final Map<String, C1838580xpt> LJIIIIZZ;

    /* loaded from: classes13.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class ButtonType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ ButtonType[] $VALUES;
            public static final ButtonType ADD;
            public static final ButtonType REMOVE;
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
                ButtonType buttonType = new ButtonType("ADD", 0, "ADD");
                ADD = buttonType;
                ButtonType buttonType2 = new ButtonType("REMOVE", 1, "REMOVE");
                REMOVE = buttonType2;
                ButtonType[] buttonTypeArr = {buttonType, buttonType2};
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
        return null;
    }

    @Override // X.C0MR9
    public final void LJIIJ(View view, C1842120xvb model) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.C0MR9
    public final void LJIIJJI(int i, C1842120xvb c1842120xvb) {
    }

    @Override // X.AbstractC1749860vWn, X.C0MRD
    public final InterfaceC1838620xpx LJ() {
        return this.LJI;
    }

    @Override // X.AbstractC1749860vWn, X.C0MRD
    public final InterfaceC1749210vVk LJFF() {
        return this.LJII;
    }

    @Override // X.AbstractC549530La8
    public final Map<String, C1838580xpt> LJIIL() {
        return this.LJIIIIZZ;
    }

    public final Conversation LJIILLIIL() {
        return (Conversation) this.LJ.getValue();
    }

    @Override // X.C0MR9
    public final C1840270xsc LJII() {
        Context contextLIZJ;
        LOCATION location = LOCATION.TOP;
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 == null || (contextLIZJ = interfaceC1838040xp1.context()) == null) {
            contextLIZJ = C1740710vI2.LIZJ();
        }
        return new C1840270xsc(location, null, false, true, Integer.valueOf(ZoomUtils.LJI(contextLIZJ, 15)), 158);
    }

    @Override // X.AbstractC549530La8
    public final String LJIILIIL(C1842120xvb model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Object obj = model.LIZJ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication");
        if (Intrinsics.areEqual(((TagApplication) obj).getApplicationId(), ((DisplayTagSetting) this.LJFF.getValue()).getCustomizedId())) {
            return Companion.ButtonType.REMOVE.getValue();
        }
        return Companion.ButtonType.ADD.getValue();
    }

    public final void LJIIZILJ(final DisplayTagSetting displayTagSetting) {
        if (LJIILLIIL() == null) {
            IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "TagApplicationCellRender, updateSetting conversation is null");
            return;
        }
        String strLIZJ = C0K4F.LIZJ(displayTagSetting);
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ImGroupSettingApi.LIZ.getClass();
        ImGroupSettingApi imGroupSettingApiLIZ = ImGroupSettingApi.Companion.LIZ();
        Conversation conversationLJIILLIIL = LJIILLIIL();
        Intrinsics.checkNotNull(conversationLJIILLIIL);
        C1831510xeU.LIZJ(imGroupSettingApiLIZ.sendGroupUpdateRequest(Long.valueOf(conversationLJIILLIIL.getConversationShortId()), 15, strLIZJ), new ApiObserver<GroupUpdateResponse>() { // from class: X.0vW9
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(GroupUpdateResponse groupUpdateResponse) {
                String string;
                String str;
                int i;
                String str2;
                InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
                GroupUpdateResponse groupUpdateResponse2 = groupUpdateResponse;
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TagApplicationCellRender, updateSetting success obj:");
                sb.append(groupUpdateResponse2);
                String conversationId = null;
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (groupUpdateResponse2 != null && groupUpdateResponse2.status_code == 0) {
                    Conversation conversationLJIILLIIL2 = this.d.LJIILLIIL();
                    Intrinsics.checkNotNull(conversationLJIILLIIL2);
                    String conversationId2 = conversationLJIILLIIL2.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                    EventBusWrapper.post(new C1749490vWC(conversationId2, displayTagSetting));
                    InterfaceC1838040xp1 interfaceC1838040xp1 = this.d.LIZ;
                    if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null) {
                        interfaceC1838030xp0LIZIZ.finish();
                    }
                } else {
                    Context contextLIZJ = C1740710vI2.LIZJ();
                    if (contextLIZJ != null) {
                        if (groupUpdateResponse2 == null || (string = groupUpdateResponse2.status_msg) == null || string.length() == 0) {
                            string = contextLIZJ.getString(R.string.__res_0x7f11452a);
                        }
                        C1745020vOz.LJIIIIZZ(contextLIZJ, string, 0, 12);
                    }
                }
                Conversation conversationLJIILLIIL3 = this.d.LJIILLIIL();
                if (conversationLJIILLIIL3 != null) {
                    conversationId = conversationLJIILLIIL3.getConversationId();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                long j = jCurrentTimeMillis;
                linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/aweme/v1/im/group/update/");
                linkedHashMap.put(Scene.SCENE_SERVICE, "group_member_tag_setting");
                if (groupUpdateResponse2 != null && groupUpdateResponse2.status_code == 0) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_success", str);
                if (groupUpdateResponse2 != null) {
                    i = groupUpdateResponse2.status_code;
                } else {
                    i = -1;
                }
                linkedHashMap.put("status_code", String.valueOf(i));
                if (groupUpdateResponse2 == null || (str2 = groupUpdateResponse2.status_msg) == null) {
                    str2 = "";
                }
                linkedHashMap.put("status_message", str2);
                linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - j));
                C1748790vV4.LJFF(conversationId, linkedHashMap);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                String string;
                ApiServerException apiServerException;
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TagApplicationCellRender, updateSetting error:");
                sb.append(e.getMessage());
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                Context contextLIZJ = C1740710vI2.LIZJ();
                String conversationId = null;
                if (contextLIZJ != null) {
                    if ((e instanceof ApiServerException) && (apiServerException = (ApiServerException) e) != null) {
                        string = apiServerException.getErrorMsg();
                    } else {
                        string = null;
                    }
                    if (string == null || string.length() == 0) {
                        string = contextLIZJ.getString(R.string.__res_0x7f11452a);
                    }
                    C1745020vOz.LJIIIIZZ(contextLIZJ, string, 0, 12);
                }
                Conversation conversationLJIILLIIL2 = this.d.LJIILLIIL();
                if (conversationLJIILLIIL2 != null) {
                    conversationId = conversationLJIILLIIL2.getConversationId();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                long j = jCurrentTimeMillis;
                linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/aweme/v1/im/group/update/");
                linkedHashMap.put(Scene.SCENE_SERVICE, "group_member_tag_setting");
                linkedHashMap.put("is_success", "0");
                linkedHashMap.put("status_code", String.valueOf(ObjectExtKt.getErrorCode(-1, e)));
                String errorMsg = ObjectExtKt.getErrorMsg(e.getMessage(), e);
                if (errorMsg == null) {
                    errorMsg = "error";
                }
                linkedHashMap.put("status_message", errorMsg);
                linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - j));
                C1748790vV4.LJFF(conversationId, linkedHashMap);
            }
        }, null);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0vVQ] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0vVj] */
    public TagApplicationCellRender(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZLLL = conversationId;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 820));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 821));
        this.LJI = new C1749050vVU() { // from class: X.0vVQ
            @Override // X.C1749050vVU, X.InterfaceC1838620xpx
            public final List<C1749060vVV> LIZLLL(C1842120xvb model) {
                Intrinsics.checkNotNullParameter(model, "model");
                Object obj = model.LIZJ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication");
                List<TagDisplayStyle> tags = ((TagApplication) obj).getTags();
                if (tags != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tags, 10));
                    Iterator<T> it = tags.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C1749060vVV(1, it.next()));
                    }
                    return arrayList;
                }
                return null;
            }

            @Override // X.C1749050vVU, X.InterfaceC1838620xpx
            public final View LJ(Context context, C1749060vVV tagData, C1842120xvb model) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(tagData, "tagData");
                Intrinsics.checkNotNullParameter(model, "model");
                return new GroupMemberTagView(context, null);
            }

            @Override // X.C1749050vVU, X.InterfaceC1838620xpx
            public final void LJFF(View tagView, C1749060vVV tagData, C1842120xvb model) {
                Intrinsics.checkNotNullParameter(tagView, "tagView");
                Intrinsics.checkNotNullParameter(tagData, "tagData");
                Intrinsics.checkNotNullParameter(model, "model");
                C1712560uYd c1712560uYd = new C1712560uYd();
                TagModel tagModel = new TagModel();
                Object obj = tagData.LIZIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bd.im.model.group.tag.TagDisplayStyle");
                tagModel.setTagDisplayStyle((TagDisplayStyle) obj);
                c1712560uYd.LIZ.LIZ = tagModel;
                c1712560uYd.LIZIZ(GroupMemberTagView.h);
                c1712560uYd.LIZ.LIZJ = false;
                c1712560uYd.LIZ(this.LIZIZ.LIZLLL);
                ((GroupMemberTagView) tagView).LIZ(c1712560uYd.LIZ);
            }
        };
        this.LJII = new InterfaceC1749210vVk() { // from class: X.0vVj
            @Override // X.InterfaceC1749210vVk
            public final C10737041s LIZ(Context context, C1842120xvb model) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(model, "model");
                Object obj = model.LIZJ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication");
                TagApplicationTips tips = ((TagApplication) obj).getTips();
                if (tips == null) {
                    return null;
                }
                C10737041s c10737041s = new C10737041s(context);
                C555440Ljf c555440Ljf = new C555440Ljf(c10737041s.a);
                c555440Ljf.LIZ("GroupMemberTagView-icon");
                String strLIZ = C1712580uYf.LIZ(tips.getIcon());
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = strLIZ;
                ImFrescoHelper.loadFresco(frescoLoadParams);
                TextView textView = c10737041s.b;
                if (textView != null) {
                    textView.setText(tips.getText());
                }
                return c10737041s;
            }
        };
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Companion.ButtonType buttonType = Companion.ButtonType.ADD;
        String value = buttonType.getValue();
        String value2 = buttonType.getValue();
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113af2);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        linkedHashMap.put(value, new C1838580xpt(value2, strLJFF, null, null, true, 108));
        Companion.ButtonType buttonType2 = Companion.ButtonType.REMOVE;
        String value3 = buttonType2.getValue();
        String value4 = buttonType2.getValue();
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f11487f);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        linkedHashMap.put(value3, new C1838580xpt(value4, strLJFF2, Integer.valueOf(R.color.TextPrimary), Integer.valueOf(R.drawable.im_bg_radius_4_bg_input4), true, 96));
        this.LJIIIIZZ = linkedHashMap;
    }

    @Override // X.AbstractC549530La8
    public final void LJIILJJIL(View view, C1842120xvb model) {
        Context context;
        Context context2;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Object obj = model.LIZJ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication");
        TagApplication tagApplication = (TagApplication) obj;
        String choose = null;
        if (Intrinsics.areEqual(model.LJI, Companion.ButtonType.ADD.getValue())) {
            DisplayTagSetting displayTagSetting = (DisplayTagSetting) this.LJFF.getValue();
            if (displayTagSetting != null) {
                choose = displayTagSetting.getCustomizedId();
            }
            ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(tagApplication, this, 70);
            if (choose != null && choose.length() != 0) {
                InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
                if (interfaceC1838040xp1 != null && (context2 = interfaceC1838040xp1.context()) != null) {
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context2);
                    Lazy lazy = ImGroupMemberTagModuleContentConfigSetting.LIZIZ;
                    String addCustomizedTagAlertTitle = ((Config) lazy.getValue()).getAddCustomizedTagAlertTitle();
                    if (addCustomizedTagAlertTitle == null) {
                        addCustomizedTagAlertTitle = context2.getString(R.string.__res_0x7f11415b);
                        Intrinsics.checkNotNullExpressionValue(addCustomizedTagAlertTitle, "getString(...)");
                    }
                    duxAlertDialogBuilder.title(addCustomizedTagAlertTitle);
                    String addCustomizedTagAlertSubtitle = ((Config) lazy.getValue()).getAddCustomizedTagAlertSubtitle();
                    if (addCustomizedTagAlertSubtitle != null) {
                        string = String.format(addCustomizedTagAlertSubtitle, Arrays.copyOf(new Object[]{tagApplication.getName()}, 1));
                        Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                    } else {
                        string = context2.getString(R.string.__res_0x7f11415a, tagApplication.getName());
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    duxAlertDialogBuilder.message(string);
                    duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f113d5f, new ALambdaS349S0300000_34((Function0) aLambdaS559S0200000_34, (Function0<Unit>) this, (TagApplicationCellRender) tagApplication, (TagApplication) 5));
                    duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f113bee, new ALambdaS610S0200000_34(this, tagApplication, 25));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.LIZ());
                }
            } else {
                aLambdaS559S0200000_34.invoke();
            }
            String str = this.LIZLLL;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(LJIILL(tagApplication, LJIILLIIL(), true));
            linkedHashMap.put("action_type", "click_add");
            C1748790vV4.LIZ(str, linkedHashMap);
            return;
        }
        DisplayTagSetting displayTagSetting2 = (DisplayTagSetting) this.LJFF.getValue();
        if (displayTagSetting2 != null) {
            choose = displayTagSetting2.getChoose();
        }
        ALambdaS99S1300000_34 aLambdaS99S1300000_34 = new ALambdaS99S1300000_34(choose, tagApplication, displayTagSetting2, this, 5);
        InterfaceC1838040xp1 interfaceC1838040xp12 = this.LIZ;
        if (interfaceC1838040xp12 != null && (context = interfaceC1838040xp12.context()) != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder2.title(context.getString(R.string.__res_0x7f114161));
            duxAlertDialogBuilder2.LJIILIIL(R.string.__res_0x7f113d5f, new ALambdaS349S0300000_34((Function0) aLambdaS99S1300000_34, (Function0<Unit>) this, (TagApplicationCellRender) tagApplication, (TagApplication) 6));
            duxAlertDialogBuilder2.LJIIIIZZ(R.string.__res_0x7f113bee, new ALambdaS610S0200000_34(this, tagApplication, 26));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder2.LIZ());
        }
        String str2 = this.LIZLLL;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(LJIILL(tagApplication, LJIILLIIL(), true));
        linkedHashMap2.put("action_type", "click_delete");
        C1748790vV4.LIZ(str2, linkedHashMap2);
    }

    public final Map<String, String> LJIILL(TagApplication tagApplication, Conversation conversation, boolean z) {
        String str;
        HashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(tagApplication, "<this>");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (z && IMExtensionsKt.isNonNullOrEmpty(((DisplayTagSetting) this.LJFF.getValue()).getCustomizedId())) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap2.put("need_double_check", str);
        String tagKey = tagApplication.getTagKey();
        String category = DisplayTagCategory.CUSTOMIZED_ITEM.getCategory();
        Integer customizedType = tagApplication.getCustomizedType();
        String applicationId = tagApplication.getApplicationId();
        if (conversation == null) {
            linkedHashMap = new HashMap();
        } else {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(ConversationExtKt.LJJJJLI(conversation));
            if (tagKey == null) {
                tagKey = "";
            }
            linkedHashMap.put("tag_type", tagKey);
            linkedHashMap.put("tag_level", "");
            if (category == null) {
                category = "";
            }
            linkedHashMap.put("tag_category", category);
            linkedHashMap.put("customized_type", String.valueOf(customizedType));
            if (applicationId == null) {
                applicationId = "";
            }
            linkedHashMap.put("customized_id", applicationId);
        }
        linkedHashMap2.putAll(linkedHashMap);
        return linkedHashMap2;
    }
}
