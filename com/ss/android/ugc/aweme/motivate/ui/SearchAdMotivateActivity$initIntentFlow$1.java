package com.ss.android.ugc.aweme.motivate.ui;

import X.AbstractC2269701Dlt;
import android.content.Context;
import android.net.Uri;
import android.widget.FrameLayout;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.motivate.ui.SearchAdMotivateActivity;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.motivate.ui.SearchAdMotivateActivity$initIntentFlow$1", f = "SearchAdMotivateActivity.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SearchAdMotivateActivity$initIntentFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SearchAdMotivateActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdMotivateActivity$initIntentFlow$1(SearchAdMotivateActivity searchAdMotivateActivity, Continuation<? super SearchAdMotivateActivity$initIntentFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = searchAdMotivateActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAdMotivateActivity$initIntentFlow$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            StateFlow<AbstractC2269701Dlt> stateFlow = this.this$0.X3().b;
            final SearchAdMotivateActivity searchAdMotivateActivity = this.this$0;
            FlowCollector<? super AbstractC2269701Dlt> flowCollector = new FlowCollector() { // from class: X.1Dph
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) throws NumberFormatException {
                    AnnieXLynxView annieXLynxView;
                    AbstractC2269701Dlt abstractC2269701Dlt = (AbstractC2269701Dlt) obj2;
                    if (abstractC2269701Dlt instanceof C2269671Dlq) {
                        final SearchAdMotivateActivity searchAdMotivateActivity2 = searchAdMotivateActivity;
                        Uri uri = ((C2269671Dlq) abstractC2269701Dlt).LIZ;
                        searchAdMotivateActivity2.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        LynxViewBuilderParams uri2 = LynxViewBuilderParams.Companion.parseUri(uri);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(ISearchService.Companion.LIZ(ISearchService.LIZ).LLFF().getBehaviors(null));
                        AnnieXLynxModel annieXLynxModelBuild = new AnnieXLynxModelBuilder("default_bid", linkedHashMap, LynxViewBuilderParams.copy$default(uri2, false, null, null, null, 0, 0, 0.0f, false, false, null, false, 0, 0, arrayList, null, null, null, false, false, false, false, null, false, 0.0f, 16769023, null), false).build(uri, true, null, null, "annieXCard");
                        searchAdMotivateActivity2.d = AnnieXApi.INSTANCE.createLynxView(searchAdMotivateActivity2, annieXLynxModelBuild);
                        LynxBDXBridge lynxBDXBridge = new LynxBDXBridge(searchAdMotivateActivity2, "search_motivate");
                        lynxBDXBridge.LJI(annieXLynxModelBuild.getLynxViewBuilderParams().LIZIZ(annieXLynxModelBuild.getSessionId()));
                        AnnieXLynxView annieXLynxView2 = searchAdMotivateActivity2.d;
                        if (annieXLynxView2 != null) {
                            lynxBDXBridge.LIZLLL(annieXLynxView2);
                            annieXLynxView2.load(annieXLynxModelBuild, null, new IAnnieXLifeCycle() { // from class: X.1FqK
                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onDataUpdated(AnnieXLynxView annieXLynxView3) {
                                    IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView3);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onFirstScreen(AnnieXLynxView annieXLynxView3) {
                                    IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView3);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onPageUpdate(AnnieXLynxView annieXLynxView3) {
                                    IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView3);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onRuntimeReady(AnnieXLynxView annieXLynxView3) {
                                    IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView3);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                                    IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                                    IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                                    IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onTimingSetup(Map<String, Object> map) {
                                    IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final String shouldRedirectImageUrl(String str) {
                                    return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView3, JSONObject jSONObject) {
                                    IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView3, jSONObject);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onLoadFail(Uri uri3, Throwable th) {
                                    IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri3, th);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onLoadStart(Uri uri3, AnnieXLynxView annieXLynxView3) {
                                    IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri3, annieXLynxView3);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onPageStart(AnnieXLynxView annieXLynxView3, String str) {
                                    IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView3, str);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onReceivedError(AnnieXLynxView annieXLynxView3, String str) {
                                    IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView3, str);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onTemplateReady(String str, boolean z) {
                                    IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView3, JSONObject jSONObject) {
                                    IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView3, jSONObject);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onReceivedError(AnnieXLynxView annieXLynxView3, LynxError lynxError) {
                                    IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView3, lynxError);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onLoadFailed(AnnieXLynxView annieXLynxView3, String str) {
                                    IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView3, str);
                                    searchAdMotivateActivity2.X3().Yk1(C2269721Dlv.LIZ);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onLoadUriSuccess(Uri uri3, AnnieXLynxView annieXLynxView3) {
                                    IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri3, annieXLynxView3);
                                    SearchAdMotivateActivity searchAdMotivateActivity3 = searchAdMotivateActivity2;
                                    searchAdMotivateActivity3.e = true;
                                    searchAdMotivateActivity3.X3().Yk1(C2269731Dlw.LIZ);
                                    SearchAdMotivateActivity searchAdMotivateActivity4 = searchAdMotivateActivity2;
                                    FrameLayout frameLayout = searchAdMotivateActivity4.c;
                                    if (frameLayout != null) {
                                        searchAdMotivateActivity4.X3().Zk1(frameLayout);
                                    }
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onModuleMethodInvoked(String str, String str2, int i2) {
                                    IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i2);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                                    IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                                    IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
                                }
                            });
                            FrameLayout frameLayout = searchAdMotivateActivity2.a;
                            if (frameLayout != null) {
                                frameLayout.addView(annieXLynxView2);
                            }
                        }
                    } else if (abstractC2269701Dlt instanceof C2269731Dlw) {
                        VideoPlayerProgressbar videoPlayerProgressbar = searchAdMotivateActivity.b;
                        if (videoPlayerProgressbar != null) {
                            videoPlayerProgressbar.setVisibility(8);
                        }
                    } else if (abstractC2269701Dlt instanceof C2269721Dlv) {
                        VideoPlayerProgressbar videoPlayerProgressbar2 = searchAdMotivateActivity.b;
                        if (videoPlayerProgressbar2 != null) {
                            videoPlayerProgressbar2.setVisibility(8);
                        }
                    } else if (abstractC2269701Dlt instanceof C2269691Dls) {
                        AnnieXLynxView annieXLynxView3 = searchAdMotivateActivity.d;
                        if (annieXLynxView3 != null) {
                            C2269691Dls c2269691Dls = (C2269691Dls) abstractC2269701Dlt;
                            annieXLynxView3.sendEvent(c2269691Dls.LIZ, FormatExtensionKtKt.toJSONObject(c2269691Dls.LIZIZ), true);
                        }
                    } else if ((abstractC2269701Dlt instanceof C2269681Dlr) && (annieXLynxView = searchAdMotivateActivity.d) != null) {
                        C2269681Dlr c2269681Dlr = (C2269681Dlr) abstractC2269701Dlt;
                        annieXLynxView.sendEvent(c2269681Dlr.LIZ, FormatExtensionKtKt.toJSONObject(c2269681Dlr.LIZIZ), true);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
