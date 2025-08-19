package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate;

import X.C2274291DtI;
import X.C2317371Fga;
import X.C415920GCl;
import X.C680150QfK;
import X.C680170QfM;
import X.C765840TuF;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC529360Kih;
import X.InterfaceC680210QfQ;
import Y.AComparatorS794S0100000_9;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.bullet.redirect.data.RedirectException;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.popup.HunterPopup;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.selects.SelectImplementation;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class PublishTitleTemplateComponent extends LogicComponent<InterfaceC529360Kih> implements InterfaceC529360Kih, InterfaceC680210QfQ, InterfaceC1882870yzK {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12616m;
    public static final String[] n;
    public final ObjectContainer a;
    public final PublishTitleTemplateComponent b;
    public final String c;
    public final MutableSharedFlow<String> d;
    public final C680150QfK e;
    public JSONObject f;
    public ClientData g;
    public Uri h;
    public Job i;
    public final Lazy j;
    public boolean k;
    public final Lazy l;

    public static final class ClientData {
        public final Map<String, Object> mobData;
        public Collection<TplList> tplList;

        private Object[] getObjects() {
            return new Object[]{this.tplList, this.mobData};
        }

        public final ClientData copy(Collection<TplList> tplList, Map<String, ? extends Object> mobData) {
            Intrinsics.checkNotNullParameter(tplList, "tplList");
            Intrinsics.checkNotNullParameter(mobData, "mobData");
            return new ClientData(tplList, mobData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ClientData) {
                return CheckNpe.checkEqual(((ClientData) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("PublishTitleTemplateComponent$ClientData:%s,%s", getObjects());
        }

        public final Map<String, Object> getMobData() {
            return this.mobData;
        }

        public final Collection<TplList> getTplList() {
            return this.tplList;
        }

        public final void setTplList(Collection<TplList> collection) {
            Intrinsics.checkNotNullParameter(collection, "<set-?>");
            this.tplList = collection;
        }

        public ClientData(Collection<TplList> tplList, Map<String, ? extends Object> mobData) {
            Intrinsics.checkNotNullParameter(tplList, "tplList");
            Intrinsics.checkNotNullParameter(mobData, "mobData");
            this.tplList = tplList;
            this.mobData = mobData;
        }
    }

    public static final class Extra {
        public final String tag;

        public final Extra copy(String str) {
            return new Extra(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Extra) && Intrinsics.areEqual(this.tag, ((Extra) obj).tag);
        }

        public int hashCode() {
            String str = this.tag;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Extra(tag=");
            sb.append(this.tag);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getTag() {
            return this.tag;
        }

        public Extra(String str) {
            this.tag = str;
        }
    }

    public static final class SdkExtra {
        public final String text;

        private Object[] getObjects() {
            return new Object[]{this.text};
        }

        public final SdkExtra copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new SdkExtra(text);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SdkExtra) {
                return CheckNpe.checkEqual(((SdkExtra) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("PublishTitleTemplateComponent$SdkExtra:%s", getObjects());
        }

        public final String getText() {
            return this.text;
        }

        public SdkExtra(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }
    }

    public static final class TplItem {
        public final String content;
        public final String key;
        public final String name;
        public final transient String tagType;
        public final String title;
        public final String type;

        public final TplItem copy(String str, String str2, String str3, String str4, String str5, String str6) {
            return new TplItem(str, str2, str3, str4, str5, str6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TplItem)) {
                return false;
            }
            TplItem tplItem = (TplItem) obj;
            return Intrinsics.areEqual(this.name, tplItem.name) && Intrinsics.areEqual(this.type, tplItem.type) && Intrinsics.areEqual(this.key, tplItem.key) && Intrinsics.areEqual(this.title, tplItem.title) && Intrinsics.areEqual(this.content, tplItem.content) && Intrinsics.areEqual(this.tagType, tplItem.tagType);
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.type;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.key;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.title;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.content;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.tagType;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TplItem(name=");
            sb.append(this.name);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(", key=");
            sb.append(this.key);
            sb.append(", title=");
            sb.append(this.title);
            sb.append(", content=");
            sb.append(this.content);
            sb.append(", tagType=");
            sb.append(this.tagType);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getContent() {
            return this.content;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getName() {
            return this.name;
        }

        public final String getTagType() {
            return this.tagType;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getType() {
            return this.type;
        }

        public TplItem(String str, String str2, String str3, String str4, String str5, String str6) {
            this.name = str;
            this.type = str2;
            this.key = str3;
            this.title = str4;
            this.content = str5;
            this.tagType = str6;
        }
    }

    public static final class TplList {
        public final List<TplItem> items;
        public final String name;
        public final String type;

        public final TplList copy(String str, String str2, List<TplItem> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new TplList(str, str2, items);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TplList)) {
                return false;
            }
            TplList tplList = (TplList) obj;
            return Intrinsics.areEqual(this.name, tplList.name) && Intrinsics.areEqual(this.type, tplList.type) && Intrinsics.areEqual(this.items, tplList.items);
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.type;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.items.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TplList(name=");
            sb.append(this.name);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(", items=");
            sb.append(this.items);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<TplItem> getItems() {
            return this.items;
        }

        public final String getName() {
            return this.name;
        }

        public final String getType() {
            return this.type;
        }

        public TplList(String str, String str2, List<TplItem> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.name = str;
            this.type = str2;
            this.items = items;
        }
    }

    @Override // X.InterfaceC529360Kih
    public final MutableSharedFlow OR() {
        return this.d;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    public final PublishPageParams s0() {
        return (PublishPageParams) this.e.getValue(this, f12616m[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        EventCenter.registerJsEventSubscriber("post_page_choose_title_template", (C765840TuF) this.l.getValue());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        EventCenter.unregisterJsEventSubscriber("post_page_choose_title_template", (C765840TuF) this.l.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PublishTitleTemplateComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        f12616m = new KProperty[]{propertyReference1Impl};
        n = new String[]{"food", "travel", "fashion", "make_up", "life", UGCMonitor.TYPE_PHOTO};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        Job job = this.i;
        if (job != null && job.isActive()) {
            return;
        }
        Job job2 = this.i;
        if (job2 != null && job2.isCompleted()) {
            return;
        }
        this.i = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C415920GCl(CoroutineExceptionHandler.Key)), null, new AnonymousClass2(null), 2, null);
    }

    public PublishTitleTemplateComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "PublishTitleTemplateComponent";
        this.d = SharedFlowKt.MutableSharedFlow(2, 0, BufferOverflow.DROP_OLDEST);
        this.e = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(585));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 239));
    }

    @Override // X.InterfaceC529360Kih
    public final void NB0(final Function1<? super Boolean, Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        if (this.h != null && this.f != null) {
            this.k = false;
            HunterPopup.Companion companion = HunterPopup.Companion;
            Context contextLJFF = C2274291DtI.LJFF(this);
            Uri uri = this.h;
            if (uri == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uri");
                uri = null;
            }
            JSONObject jSONObject = this.f;
            if (jSONObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientDataJson");
                jSONObject = null;
            }
            companion.showPopup(contextLJFF, uri, null, new HunterDynamicData(null, jSONObject, null, null, null, null, null, null, 1021), new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0Gml
                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onBottomSheetDismissed() {
                    onDismiss.invoke(Boolean.valueOf(this.k));
                }
            });
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$onResume$2", f = "PublishTitleTemplateComponent.kt", i = {}, l = {373}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$onResume$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PublishTitleTemplateComponent.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$onResume$2$1", f = "PublishTitleTemplateComponent.kt", i = {}, l = {250}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$onResume$2$1, reason: invalid class name */
        /* loaded from: classes6.dex */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public Object L$0;
            public int label;
            public final /* synthetic */ PublishTitleTemplateComponent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PublishTitleTemplateComponent publishTitleTemplateComponent, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = publishTitleTemplateComponent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                PublishTitleTemplateComponent publishTitleTemplateComponent;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        publishTitleTemplateComponent = (PublishTitleTemplateComponent) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    publishTitleTemplateComponent = this.this$0;
                    this.L$0 = publishTitleTemplateComponent;
                    this.label = 1;
                    publishTitleTemplateComponent.getClass();
                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    AnnieX annieX = AnnieX.INSTANCE;
                    Context applicationContext = C2274291DtI.LJFF(publishTitleTemplateComponent).getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                    annieX.getClass();
                    if (!Boxing.boxBoolean(AnnieX.LJFF((Application) applicationContext).redirect("aweme://annie_redirect?entry=publish_text_template&default_schema=aweme%3A%2F%2Fhunter_popup%2F%3Fsurl%3Dhttps%253A%252F%252Flf-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252Fgrowth%252Fluckycat%252Flynx%252Fcamera_publish_template%252Ftemplate_popup%252Ftemplate.js%26height_percent%3D57%26disable_outside_click_close%3D0%26gravity%3Dbottom%26drag_by_gesture%3D1%26drag_height_percent%3D57%26enable_pull_down_close%3D1%26radius%3D16%26mask_bg_color%3D0202027f%26radius_use_dp%3D1%26enable_font_scale%3D1%26enable_view_zoom%3D1", new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.0LQL
                        @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                        public final void onSuccess(String finalSchema) {
                            Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                            Continuation<String> continuation = safeContinuation;
                            Result.m1866constructorimpl(finalSchema);
                            continuation.resumeWith(finalSchema);
                        }

                        @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                        public final void onFail(int i2, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            Continuation<String> continuation = safeContinuation;
                            Object objCreateFailure = ResultKt.createFailure(new RedirectException(i2, msg, null));
                            Result.m1866constructorimpl(objCreateFailure);
                            continuation.resumeWith(objCreateFailure);
                        }
                    })).booleanValue()) {
                        Object objCreateFailure = ResultKt.createFailure(new RedirectException(-1, "", null));
                        Result.m1866constructorimpl(objCreateFailure);
                        safeContinuation.resumeWith(objCreateFailure);
                    }
                    obj = safeContinuation.getOrThrow();
                    if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                Uri uri = Uri.parse((String) obj);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                publishTitleTemplateComponent.h = uri;
                PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
                Uri uri2 = this.this$0.h;
                if (uri2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uri");
                    uri2 = null;
                }
                prefetchV2.prefetchBySchemaUri(uri2, null, "default_bid");
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Throwable th = null;
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(PublishTitleTemplateComponent.this, null), 3, null);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new PublishTitleTemplateComponent$onResume$2$template$1(PublishTitleTemplateComponent.this, null), 3, null);
                Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new PublishTitleTemplateComponent$onResume$2$result$1(PublishTitleTemplateComponent.this, null), 3, null);
                InputStream inputStreamOpen = C2274291DtI.LJFF(PublishTitleTemplateComponent.this).getAssets().open("default_publish_text_template.json");
                PublishTitleTemplateComponent publishTitleTemplateComponent = PublishTitleTemplateComponent.this;
                try {
                    Gson gson = C2317371Fga.LIZIZ;
                    Intrinsics.checkNotNull(inputStreamOpen);
                    List list = (List) gson.fromJson(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), new TypeToken<List<? extends TplList>>() { // from class: X.0GCV
                    }.getType());
                    Pair[] pairArr = new Pair[6];
                    if (!publishTitleTemplateComponent.s0().a.getFromData().isFromNotes() && !publishTitleTemplateComponent.s0().a.getFromData().isFromNotesWithoutSkip()) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    pairArr[0] = TuplesKt.to("is_note", Boxing.boxInt(i));
                    pairArr[1] = TuplesKt.to("shoot_way", publishTitleTemplateComponent.s0().a.getMobData().getEditReportModel().getShootWay());
                    pairArr[2] = TuplesKt.to("content_type", publishTitleTemplateComponent.s0().a.getMobData().getContentType());
                    pairArr[3] = TuplesKt.to("content_source", publishTitleTemplateComponent.s0().a.getMobData().getContentSource());
                    pairArr[4] = TuplesKt.to("is_multi_content", Boxing.boxInt(publishTitleTemplateComponent.s0().a.getMobData().isMultiContent()));
                    PublishData publishData = publishTitleTemplateComponent.s0().a;
                    if (!(publishData instanceof EditModelPublishData)) {
                        if (publishData instanceof CreationDataPublishData) {
                            pairArr[5] = TuplesKt.to("pic_cnt", Boxing.boxInt(((CreationDataPublishData) publishData).getCreationData().getEditorData().getMediaCount().LIZIZ));
                            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                            Intrinsics.checkNotNull(list);
                            ClientData clientData = new ClientData(list, mapMapOf);
                            publishTitleTemplateComponent.g = clientData;
                            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C2317371Fga.LIZIZ, clientData);
                            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
                            publishTitleTemplateComponent.f = jSONObjectAnyToJSONObject;
                            CloseableKt.closeFinally(inputStreamOpen, null);
                            PublishTitleTemplateComponent publishTitleTemplateComponent2 = PublishTitleTemplateComponent.this;
                            SelectImplementation selectImplementation = new SelectImplementation(getContext());
                            selectImplementation.invoke(deferredAsync$default.getOnAwait(), new PublishTitleTemplateComponent$onResume$2$3$1(publishTitleTemplateComponent2, deferredAsync$default2, null));
                            selectImplementation.invoke(deferredAsync$default2.getOnAwait(), new PublishTitleTemplateComponent$onResume$2$3$2(publishTitleTemplateComponent2, deferredAsync$default, null));
                            this.label = 1;
                            if (selectImplementation.doSelect(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        ((EditModelPublishData) publishData).getEditModel();
                        throw new UnsupportedBranchException();
                    }
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.com.com7.titletemplate.PublishTitleTemplateComponent$onResume$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        throw th2;
                    } catch (Throwable th4) {
                        th = th4;
                        th = th2;
                        CloseableKt.closeFinally(inputStreamOpen, th);
                        throw th;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t0(kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.Float>> r9) throws com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$1
            if (r0 == 0) goto Lc1
            r6 = r9
            com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$1 r6 = (com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc1
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r7 = 2
            r4 = 0
            r2 = 1
            if (r0 == 0) goto L29
            if (r0 == r2) goto L6f
            if (r0 != r7) goto Lc8
            java.lang.Object r3 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            return r3
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = X.C0TRM.LJIJI()
            if (r0 != 0) goto L33
            return r4
        L33:
            com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer r0 = com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer.LIZ
            r0.LIZIZ()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$result$1 r0 = new com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$result$1
            r0.<init>()
            com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$result$1 r0 = (com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$result$1) r0
            java.util.Map r3 = kotlin.collections.MapsKt.withDefaultMutable(r1, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer.LJFF
            java.lang.Object r0 = r0.getValue()
            kotlinx.coroutines.flow.SharedFlow r0 = (kotlinx.coroutines.flow.SharedFlow) r0
            java.util.List r0 = r0.getReplayCache()
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != 0) goto L6d
            kotlinx.coroutines.flow.SharedFlow r0 = com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer.LIZ()
            r6.L$0 = r8
            r6.L$1 = r3
            r6.label = r2
            java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.first(r0, r6)
            if (r0 != r5) goto L6d
            return r5
        L6d:
            r2 = r8
            goto L7a
        L6f:
            java.lang.Object r3 = r6.L$1
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent r2 = (com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L7a:
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams r0 = r2.s0()
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r1 = r0.a
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData
            if (r0 != 0) goto Ld6
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData r1 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData) r1
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r1.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            kotlin.sequences.Sequence r1 = kotlin.collections.CollectionsKt.asSequence(r0)
            com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$1 r0 = com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$1.INSTANCE
            kotlin.sequences.Sequence r1 = kotlin.sequences.SequencesKt.flatMapIterable(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$2 r0 = new kotlin.jvm.internal.MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$2
                static {
                    /*
                        com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$2 r0 = new com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$2
                        r0.<init>()
                        
                        // error: 0x0005: SPUT 
  (r0 I:com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$2)
 com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$2.INSTANCE com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$2.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData> r3 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData.class
                        java.lang.String r2 = "getDraftDirFilePath()Ljava/lang/String;"
                        r1 = 0
                        java.lang.String r0 = "draftDirFilePath"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$2.<init>():void");
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r2
                        java.lang.String r0 = r2.getDraftDirFilePath()
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$2.get(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(java.lang.Object r1, java.lang.Object r2) {
                    /*
                        r0 = this;
                        com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r1
                        java.lang.String r2 = (java.lang.String) r2
                        r1.setDraftDirFilePath(r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$framePath$1$2.set(java.lang.Object, java.lang.Object):void");
                }
            }
            kotlin.sequences.Sequence r1 = kotlin.sequences.SequencesKt.map(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$2 r0 = new com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$2
            r0.<init>(r1, r4)
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.callbackFlow(r0)
            X.0Gmk r0 = new X.0Gmk
            r0.<init>()
            r6.L$0 = r3
            r6.L$1 = r4
            r6.label = r7
            java.lang.Object r0 = r1.collect(r0, r6)
            if (r0 != r5) goto L28
            return r5
        Lc1:
            com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$1 r6 = new com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$1
            r6.<init>(r8, r9)
            goto L12
        Lc8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Ld0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        Ld6:
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData r1 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData) r1
            r1.getEditModel()
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException r0 = new com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent.t0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void u0(TplList tplList, Map map) {
        if (!Intrinsics.areEqual(tplList.getType(), "hot")) {
            return;
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(tplList.getItems(), new AComparatorS794S0100000_9(new AComparatorS794S0100000_9(map, 3), 4));
    }
}
