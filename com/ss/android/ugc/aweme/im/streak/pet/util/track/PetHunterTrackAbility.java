package com.ss.android.ugc.aweme.im.streak.pet.util.track;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.IHunterAbilityService;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.streak.pet.settings.IMStreakAchievePageMatcher;
import com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes12.dex */
public final class PetHunterTrackAbility implements IHunterAbilityService {
    public static volatile PetHunterTrackAbility LIZ;

    public static PetHunterTrackAbility LIZIZ() {
        if (LIZ == null) {
            synchronized (PetHunterTrackAbility.class) {
                if (LIZ == null) {
                    LIZ = new PetHunterTrackAbility();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbilityService
    public final List<IHunterAbility> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new IHunterAbility() { // from class: X.1FpV
            public String a = "";
            public String b = "";

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IAnnieXLifeCycle getAnnieXLifecycle() {
                return null;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onJSRuntimeReady() {
                IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final String getAbilityId() {
                return IHunterAbility.DefaultImpls.getAbilityId(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletLifeCycle getBulletLifecycle() {
                return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletPerfClient getBulletPerfClient() {
                return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final List<View> getChildViews() {
                return IHunterAbility.DefaultImpls.getChildViews(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onDestroy() {
                IHunterAbility.DefaultImpls.onDestroy(this);
                LIZIZ("onHunterDestroy");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBind(HunterContext hunterContext) {
                IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessUri(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadSuccess(String str) {
                IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final void processRawSchema(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void LLIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
            }

            public final void LIZIZ(String str) {
                PetElfReportManager.LJIIIIZZ(-1, this.a, this.b, str);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindEnd(HunterBindParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IHunterAbility.DefaultImpls.onHunterBindEnd(this, params);
                LIZIZ("onHunterBindEnd");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindStart(HunterBindParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IHunterAbility.DefaultImpls.onHunterBindStart(this, params);
                LIZIZ("onHunterBindStart");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewEnd(HunterCreateViewParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, params);
                LIZIZ("onHunterCreateViewEnd");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewStart(HunterCreateViewParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, params);
                LIZIZ("onHunterCreateViewStart");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadEnd(HunterLoadParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IHunterAbility.DefaultImpls.onHunterLoadEnd(this, params);
                LIZIZ("onHunterLoadEnd");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadStart(HunterLoadParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IHunterAbility.DefaultImpls.onHunterLoadStart(this, params);
                LIZIZ("onHunterLoadStart");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessEnd(HunterProcessParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IHunterAbility.DefaultImpls.onHunterProcessEnd(this, params);
                LIZIZ("onHunterProcessEnd");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessStart(HunterProcessParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IHunterAbility.DefaultImpls.onHunterProcessStart(this, params);
                LIZIZ("onHunterProcessStart");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
                LIZIZ("onHunterProcessTemplateData");
            }

            public static String LIZ(Uri uri) {
                String queryParameterSafely;
                Long longOrNull;
                String conversationId;
                String queryParameterSafely2;
                String conversationId2;
                if (uri == null || (queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "conversation_id")) == null) {
                    queryParameterSafely = "";
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(queryParameterSafely);
                if (conversationLJII == null || (conversationId2 = conversationLJII.getConversationId()) == null) {
                    if (uri != null && (queryParameterSafely2 = SchemaUtilsKt.getQueryParameterSafely(uri, "conversation_short_id")) != null) {
                        longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameterSafely2);
                    } else {
                        longOrNull = null;
                    }
                    Conversation conversationLJI = C1723450uqC.LIZ().LJI(longOrNull);
                    if (conversationLJI == null || (conversationId = conversationLJI.getConversationId()) == null) {
                        return "";
                    }
                    return conversationId;
                }
                return conversationId2;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final boolean matchRules(HunterContext hunterContext) {
                String queryParameterSafely;
                boolean z;
                Uri uri;
                String queryParameterSafely2;
                String queryParameterSafely3;
                Uri uri2;
                if (hunterContext == null || (uri2 = hunterContext.LIZIZ) == null || (queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri2, "hunter_pet_track_enter_from")) == null) {
                    queryParameterSafely = "";
                }
                this.a = queryParameterSafely;
                if (queryParameterSafely.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                Uri uri3 = null;
                if (z) {
                    C0URS c0urs = IMStreakAchievePageMatcher.LIZ;
                    if (hunterContext != null && (uri = hunterContext.LIZIZ) != null && (queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(uri, "channel")) != null && (queryParameterSafely3 = RouterServiceKt.getQueryParameterSafely(uri, "bundle")) != null) {
                        Lazy lazy = IMStreakAchievePageMatcher.LIZIZ;
                        if (((C0URS) lazy.getValue()).LIZIZ().contains(queryParameterSafely2) && ((C0URS) lazy.getValue()).LIZ().contains(queryParameterSafely3)) {
                            this.a = "achievePage";
                            if (hunterContext != null) {
                                uri3 = hunterContext.LIZIZ;
                            }
                            String strLIZ = LIZ(uri3);
                            this.b = strLIZ;
                            PetElfReportManager.LIZJ(strLIZ);
                            return true;
                        }
                    }
                    return false;
                }
                if (hunterContext != null) {
                    uri3 = hunterContext.LIZIZ;
                }
                this.b = LIZ(uri3);
                return true;
            }
        });
    }
}
