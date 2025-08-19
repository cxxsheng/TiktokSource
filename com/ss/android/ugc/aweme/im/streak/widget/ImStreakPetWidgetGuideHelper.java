package com.ss.android.ugc.aweme.im.streak.widget;

import X.C1120360f9T;
import X.C1123410fEO;
import X.C15NB;
import X.C15NF;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1747820vTV;
import X.C1748600vUl;
import X.C1748690vUu;
import X.C20548215Lx;
import X.C20553215Nv;
import X.C552550Lf0;
import X.InterfaceC1111810evg;
import X.InterfaceC1123430fEQ;
import X.InterfaceC1241404mf;
import android.app.Activity;
import android.content.Context;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.FireWidgetGuideFrequencyConfig;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.utils.IMResManager;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.widget.utils.ResFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetGuideExp;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetGuideLocalTestExp;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetSetting;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetWebpGuideExp;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetGuideHelper;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS103S0400000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ImStreakPetWidgetGuideHelper {
    public static boolean LIZ;
    public static final ImStreakPetWidgetGuideHelper$requsetStreakWidgetInstallEvent$1 LIZIZ = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetGuideHelper$requsetStreakWidgetInstallEvent$1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            XReadableMap params;
            XReadableMap map;
            Map<String, Object> map2;
            JSONObject jSONObject;
            String strOptString;
            Conversation conversationLJII;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            String eventName = jsEvent.getEventName();
            IMModuleTag iMModuleTag = IMModuleTag.IM_WIDGET;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requsetStreakWidgetInstallEvent, jsEvent is eventName");
            sb.append(eventName);
            T tLJ = 0;
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!Intrinsics.areEqual(eventName, "im.requestStreakElfWidgetInstall") || (params = jsEvent.getParams()) == null || (map = params.getMap("extra_params")) == null || (map2 = map.toMap()) == null || (jSONObject = FormatExtensionKtKt.toJSONObject(map2)) == null || (strOptString = jSONObject.optString("conversation_id")) == null || (conversationLJII = C1723450uqC.LIZ().LJII(strOptString)) == null) {
                return;
            }
            String strLJIJ = ConversationExtKt.LJIJ(conversationLJII);
            if (strLJIJ != null && strLJIJ.length() != 0) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                Activity activityLJ = C1740710vI2.LJ();
                if (activityLJ != null) {
                    tLJ = DuxToastV2.LJ(DuxToastV2.INSTANCE, activityLJ, new InterfaceC1241404mf() { // from class: X.0fEM
                        @Override // X.InterfaceC1241404mf
                        public final void LIZ(PopupToast toast) {
                            Intrinsics.checkNotNullParameter(toast, "toast");
                            IMLog2.LJIIJ(IMModuleTag.IM_WIDGET, "loading self Close", null);
                            IDuxToastOperation iDuxToastOperation = objectRef2.element;
                            if (iDuxToastOperation != null) {
                                iDuxToastOperation.dismiss();
                            }
                            ImStreakPetWidgetGuideHelper.LIZ = true;
                        }
                    }, true, false, null, 56);
                }
                objectRef2.element = tLJ;
                objectRef.element = tLJ;
                ImStreakPetWidgetManager imStreakPetWidgetManager = ImStreakPetWidgetManager.LIZ;
                Context contextLIZJ = C1740710vI2.LIZJ();
                ALambdaS103S0400000_25 aLambdaS103S0400000_25 = new ALambdaS103S0400000_25(objectRef, (Ref.ObjectRef<IDuxToastOperation>) params, (XReadableMap) jSONObject, (JSONObject) this, (ImStreakPetWidgetGuideHelper$requsetStreakWidgetInstallEvent$1) 3);
                imStreakPetWidgetManager.getClass();
                ImStreakPetWidgetManager.LIZLLL(contextLIZJ, strLJIJ, aLambdaS103S0400000_25);
                return;
            }
            C20553215Nv.LIZIZ.LJJIIZI("getStreakPetWidgetGuideView secUid is empty");
        }
    };
    public static final C1123410fEO LIZJ = new InterfaceC1111810evg() { // from class: X.0fEO
        @Override // X.InterfaceC1111810evg
        public final void LIZJ(C1120360f9T desktopRequestDataProxy) throws JSONException {
            Intrinsics.checkNotNullParameter(desktopRequestDataProxy, "desktopRequestDataProxy");
            IMModuleTag iMModuleTag = IMModuleTag.IM_WIDGET;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImStreakPetWidgetGuideHelper onDesktopAppStatusChange ");
            sb.append(desktopRequestDataProxy.LIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!Intrinsics.areEqual(desktopRequestDataProxy.LIZ, "im_streak_pet_widget") || !Intrinsics.areEqual(desktopRequestDataProxy.LJII, "install")) {
                return;
            }
            JSONObject jSONObject = desktopRequestDataProxy.LJFF;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("widget_type", "streak_pet_elf_widget");
            CommonExtKt.LJJL(jSONObject2, jSONObject);
            C1866710yZG.LJI("streak_monster_widget_add_success", jSONObject2);
        }

        @Override // X.InterfaceC1111810evg
        public final void LIZ(C1120360f9T desktopRequestDataProxy) throws JSONException {
            Intrinsics.checkNotNullParameter(desktopRequestDataProxy, "desktopRequestDataProxy");
            IMModuleTag iMModuleTag = IMModuleTag.IM_WIDGET;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImStreakPetWidgetGuideHelper onDesktopAppGuideShow ");
            sb.append(desktopRequestDataProxy.LIZ);
            String strOptString = null;
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!Intrinsics.areEqual(desktopRequestDataProxy.LIZ, "im_streak_pet_widget")) {
                return;
            }
            JSONObject jSONObject = desktopRequestDataProxy.LJFF;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("conversation_id");
            }
            if (strOptString != null && strOptString.length() != 0) {
                FireWidgetGuideFrequencyConfig fireWidgetGuideFrequencyConfigLIZIZ = ImStreakPetWidgetGuideHelper.LIZIZ();
                if (fireWidgetGuideFrequencyConfigLIZIZ == null) {
                    fireWidgetGuideFrequencyConfigLIZIZ = new FireWidgetGuideFrequencyConfig();
                }
                fireWidgetGuideFrequencyConfigLIZIZ.getShowFQ().add(new FireWidgetGuideFrequencyConfig.ItemConfig(strOptString, System.currentTimeMillis()));
                ImStreakPetWidgetGuideHelper.LIZJ(fireWidgetGuideFrequencyConfigLIZIZ);
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(strOptString);
            if (conversationLJII == null) {
                return;
            }
            String strLJIJ = ConversationExtKt.LJIJ(conversationLJII);
            if (strLJIJ != null && strLJIJ.length() != 0) {
                C552550Lf0.LIZIZ.remove(strLJIJ);
            }
            JSONObject jSONObject2 = desktopRequestDataProxy.LJFF;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("widget_type", "streak_pet_elf_widget");
            CommonExtKt.LJJL(jSONObject3, jSONObject2);
            C1866710yZG.LJI("show_im_widget_guide_page", jSONObject3);
        }

        @Override // X.InterfaceC1111810evg
        public final void LIZIZ(C1120360f9T desktopRequestDataProxy) throws JSONException {
            String str;
            Intrinsics.checkNotNullParameter(desktopRequestDataProxy, "desktopRequestDataProxy");
            IMModuleTag iMModuleTag = IMModuleTag.IM_WIDGET;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImStreakPetWidgetGuideHelper onDesktopAppGuideClick ");
            sb.append(desktopRequestDataProxy.LIZ);
            String strOptString = null;
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!Intrinsics.areEqual(desktopRequestDataProxy.LIZ, "im_streak_pet_widget")) {
                return;
            }
            if (Intrinsics.areEqual(desktopRequestDataProxy.LJI, "install")) {
                str = "add";
            } else {
                str = "close";
            }
            JSONObject jSONObject = desktopRequestDataProxy.LJFF;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("conversation_id");
            }
            if (Intrinsics.areEqual(desktopRequestDataProxy.LJI, "install") && strOptString != null && strOptString.length() != 0) {
                FireWidgetGuideFrequencyConfig fireWidgetGuideFrequencyConfigLIZIZ = ImStreakPetWidgetGuideHelper.LIZIZ();
                if (fireWidgetGuideFrequencyConfigLIZIZ == null) {
                    fireWidgetGuideFrequencyConfigLIZIZ = new FireWidgetGuideFrequencyConfig();
                }
                fireWidgetGuideFrequencyConfigLIZIZ.getClickFQ().add(new FireWidgetGuideFrequencyConfig.ItemConfig(strOptString, System.currentTimeMillis()));
                ImStreakPetWidgetGuideHelper.LIZJ(fireWidgetGuideFrequencyConfigLIZIZ);
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(strOptString);
            if (conversationLJII == null) {
                return;
            }
            C552550Lf0.LIZJ = ConversationExtKt.LJIJ(conversationLJII);
            JSONObject jSONObject2 = new JSONObject();
            CommonExtKt.LJJL(jSONObject2, desktopRequestDataProxy.LJFF);
            jSONObject2.put("button_name", str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("widget_type", "streak_pet_elf_widget");
            CommonExtKt.LJJL(jSONObject3, jSONObject2);
            C1866710yZG.LJI("click_im_widget_guide_page", jSONObject3);
        }
    };

    public static FireWidgetGuideFrequencyConfig LIZIZ() {
        if (IMStreakPetWidgetWebpGuideExp.LIZ()) {
            ChatRoomKevaConfig.Companion.getClass();
            return C20548215Lx.LIZ().getPetWidgetWebpDialogFrequency();
        }
        ChatRoomKevaConfig.Companion.getClass();
        return C20548215Lx.LIZ().getFireWidgetDialogFrequencyNew();
    }

    public static void LIZJ(FireWidgetGuideFrequencyConfig fireWidgetGuideFrequencyConfig) {
        if (IMStreakPetWidgetWebpGuideExp.LIZ()) {
            ChatRoomKevaConfig.Companion.getClass();
            C20548215Lx.LIZ().setPetWidgetWebpDialogFrequency(fireWidgetGuideFrequencyConfig);
        } else {
            ChatRoomKevaConfig.Companion.getClass();
            C20548215Lx.LIZ().setFireWidgetDialogFrequencyNew(fireWidgetGuideFrequencyConfig);
        }
    }

    public static void LIZLLL(final long j, final String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJ(conversationId, new Function1<C15NB, Unit>() { // from class: com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetGuideHelper$tryShowStreakPetWidgetGuide$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C15NB c15nb) throws JSONException {
                boolean z;
                C1747820vTV c1747820vTV;
                String strLIZ;
                C15NB it = c15nb;
                Intrinsics.checkNotNullParameter(it, "it");
                StreakState streakState = it.a;
                Intrinsics.checkNotNullParameter(streakState, "<this>");
                boolean z2 = false;
                if (streakState == StreakState.LIGHT) {
                    z = true;
                } else {
                    z = false;
                }
                Long lValueOf = null;
                if (z && (c1747820vTV = it.i) != null && (strLIZ = c1747820vTV.LIZ()) != null && strLIZ.length() != 0) {
                    if (ImStreakPetWidgetGuideHelper.LIZ(conversationId, false) && j >= IMStreakPetWidgetSetting.LIZ().LJI()) {
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("conversation_id", conversationId);
                        if (conversationLJII != null) {
                            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
                        }
                        jSONObject.put("conversation_short_id", lValueOf);
                        jSONObject.put("widget_source", "chat_quit");
                        jSONObject.put("params_for_special", "hamlet");
                        C1120360f9T c1120360f9T = new C1120360f9T("im_streak_pet_widget", "im_streak_pet_widget_guide", "image_medium_screen", jSONObject, null, null, null, null, null, 472);
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        platformAbility.getUg().LIZIZ("im_streak_pet_widget_guide");
                        InterfaceC1123430fEQ ug = platformAbility.getUg();
                        if (((Number) IMStreakPetWidgetGuideLocalTestExp.LIZ.getValue()).intValue() == 1) {
                            z2 = true;
                        }
                        ug.LJIILL(c1120360f9T, !z2);
                    } else {
                        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("can not show pet widget guide ");
                        sb.append(j);
                        C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), null, 6);
                    }
                } else {
                    C1748600vUl.LJFF(C1748600vUl.LIZ, "not light or petId is not empty", null, 6);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static boolean LIZ(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (((Number) IMStreakPetWidgetGuideLocalTestExp.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        if (C1748690vUu.LIZIZ(C552550Lf0.LIZ())) {
            C1748600vUl.LJFF(C1748600vUl.LIZ, "hasInstall widget", null, 6);
            return false;
        }
        if (((Number) IMStreakPetWidgetGuideExp.LIZ.getValue()).intValue() == 1) {
            FireWidgetGuideFrequencyConfig fireWidgetGuideFrequencyConfigLIZIZ = LIZIZ();
            if (fireWidgetGuideFrequencyConfigLIZIZ != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iLJFF = IMStreakPetWidgetSetting.LIZ().LJFF();
                List<FireWidgetGuideFrequencyConfig.ItemConfig> showFQ = fireWidgetGuideFrequencyConfigLIZIZ.getShowFQ();
                ArrayList arrayList = new ArrayList();
                for (Object obj : showFQ) {
                    if (((FireWidgetGuideFrequencyConfig.ItemConfig) obj).getTime() >= jCurrentTimeMillis - (iLJFF * 86400000)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((FireWidgetGuideFrequencyConfig.ItemConfig) it.next()).getConversationId());
                }
                int size = CollectionsKt___CollectionsKt.toSet(arrayList2).size();
                if (size >= IMStreakPetWidgetSetting.LIZ().LJ()) {
                    C1748600vUl c1748600vUl = C1748600vUl.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("all con 24hour count ");
                    sb.append(size);
                    C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), null, 6);
                } else {
                    List<FireWidgetGuideFrequencyConfig.ItemConfig> showFQ2 = fireWidgetGuideFrequencyConfigLIZIZ.getShowFQ();
                    C1748600vUl c1748600vUl2 = C1748600vUl.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("single all show count: ");
                    sb2.append(showFQ2.size());
                    C1748600vUl.LJFF(c1748600vUl2, StringBuilderCache.release(sb2), null, 6);
                    List<FireWidgetGuideFrequencyConfig.ItemConfig> clickFQ = fireWidgetGuideFrequencyConfigLIZIZ.getClickFQ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("single click all show count: ");
                    sb3.append(clickFQ.size());
                    C1748600vUl.LJFF(c1748600vUl2, StringBuilderCache.release(sb3), null, 6);
                    if (showFQ2.size() - clickFQ.size() >= IMStreakPetWidgetSetting.LIZ().LIZJ()) {
                        Iterator<T> it2 = showFQ2.iterator();
                        if (it2.hasNext()) {
                            long time = ((FireWidgetGuideFrequencyConfig.ItemConfig) it2.next()).getTime();
                            while (it2.hasNext()) {
                                long time2 = ((FireWidgetGuideFrequencyConfig.ItemConfig) it2.next()).getTime();
                                if (time < time2) {
                                    time = time2;
                                }
                            }
                            int iLIZLLL = IMStreakPetWidgetSetting.LIZ().LIZLLL();
                            C1748600vUl c1748600vUl3 = C1748600vUl.LIZ;
                            StringBuilder sb4 = new StringBuilder("single all show count:");
                            sb4.append(showFQ2.size());
                            sb4.append(", passed time: $");
                            long j = jCurrentTimeMillis - time;
                            sb4.append(((j / 1000) / 60.0f) / 60);
                            C1748600vUl.LJFF(c1748600vUl3, sb4.toString(), null, 6);
                            if (j <= iLIZLLL * 86400000) {
                                C1748600vUl.LJFF(c1748600vUl3, "in exitDay", null, 6);
                            } else {
                                C1748600vUl.LJFF(c1748600vUl3, "clickFQ clear", null, 6);
                                fireWidgetGuideFrequencyConfigLIZIZ.getShowFQ().clear();
                                fireWidgetGuideFrequencyConfigLIZIZ.getClickFQ().clear();
                                LIZJ(fireWidgetGuideFrequencyConfigLIZIZ);
                            }
                        } else {
                            throw new NoSuchElementException();
                        }
                    }
                }
                C1748600vUl.LJFF(C1748600vUl.LIZ, "not match frequency limit", null, 6);
                return false;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            if (conversationLJII == null) {
                return false;
            }
            String strLJIJ = ConversationExtKt.LJIJ(conversationLJII);
            if (strLJIJ != null && strLJIJ.length() != 0) {
                if (!z) {
                    C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
                    if (!c20553215Nv.LJJIII().LJIIJJI(strLJIJ)) {
                        c20553215Nv.LJJIIZI("ImStreakPetSceneStrategyConfig canExecute hasStreakPetWidgetGuideData is false");
                        return false;
                    }
                    IMResManager iMResManager = IMResManager.LIZ;
                    ResFetchScene resFetchScene = ResFetchScene.WIDGET;
                    iMResManager.getClass();
                    if (!IMResManager.LIZLLL(resFetchScene)) {
                        IMResManager.LIZ(resFetchScene);
                        C1748600vUl.LJFF(C1748600vUl.LIZ, "res not ready", null, 6);
                        return false;
                    }
                }
                C1748600vUl.LJFF(C1748600vUl.LIZ, "can show pet widget guide", null, 6);
                return true;
            }
            C20553215Nv.LIZIZ.LJJIIZI("ImStreakPetSceneStrategyConfig canExecute secUid is empty");
            return false;
        }
        C1748600vUl.LJFF(C1748600vUl.LIZ, "exp not enable pet widget guide", null, 6);
        return false;
    }
}
