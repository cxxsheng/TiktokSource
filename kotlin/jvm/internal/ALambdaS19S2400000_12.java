package kotlin.jvm.internal;

import X.C1387700m6f;
import X.C2268221DjV;
import X.C502410JgK;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.MemoriesComposerBridgeService;
import com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesLaunchServiceImpl;
import com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesLaunchServiceImpl$startEditPage$2$1$1;
import com.ss.android.ugc.aweme.port.BridgeCallback;
import com.ss.android.ugc.aweme.port.EditBridgeCallback;
import com.ss.android.ugc.aweme.search.service.SearchVideoEditorImpl;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IStartEditPageCallback;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.creation.publish.AnchorInteractionType;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public class ALambdaS19S2400000_12 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S2400000_12 aLambdaS19S2400000_12, Object obj, Object obj2) {
        EndResult result = (EndResult) obj;
        PublishModel model = (PublishModel) obj2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        ((IComposerService) aLambdaS19S2400000_12.l3).callbackService().removeCallback(aLambdaS19S2400000_12.s0);
        if (result instanceof C502410JgK) {
            IComposerToolsService.ICreativeToast iCreativeToast = (IComposerToolsService.ICreativeToast) ((Ref.ObjectRef) aLambdaS19S2400000_12.l4).element;
            if (iCreativeToast != null) {
                iCreativeToast.hide();
            }
            SearchVideoEditorImpl searchVideoEditorImpl = (SearchVideoEditorImpl) aLambdaS19S2400000_12.l5;
            Activity activity = (Activity) aLambdaS19S2400000_12.l2;
            String str = aLambdaS19S2400000_12.s1;
            searchVideoEditorImpl.getClass();
            SearchVideoEditorImpl.LJ(activity, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S2400000_12 aLambdaS19S2400000_12, Object obj, Object obj2) {
        EndResult result = (EndResult) obj;
        PublishModel model = (PublishModel) obj2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        ((IComposerService) aLambdaS19S2400000_12.l3).callbackService().removeCallback(aLambdaS19S2400000_12.s0);
        if (result instanceof C502410JgK) {
            IComposerToolsService.ICreativeToast iCreativeToast = (IComposerToolsService.ICreativeToast) ((Ref.ObjectRef) aLambdaS19S2400000_12.l4).element;
            if (iCreativeToast != null) {
                iCreativeToast.hide();
            }
            SearchVideoEditorImpl searchVideoEditorImpl = (SearchVideoEditorImpl) aLambdaS19S2400000_12.l5;
            Activity activity = (Activity) aLambdaS19S2400000_12.l2;
            String str = aLambdaS19S2400000_12.s1;
            searchVideoEditorImpl.getClass();
            SearchVideoEditorImpl.LJ(activity, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S2400000_12 aLambdaS19S2400000_12, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[LaunchService] result:");
        sb.append(zBooleanValue);
        C1387700m6f.LJI(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesLaunchServiceImpl$startEditPage$2$1$1(zBooleanValue2, (LaunchConfig) aLambdaS19S2400000_12.l4, zBooleanValue, null), 2, null);
        if (!zBooleanValue) {
            IStartEditPageCallback iStartEditPageCallback = (IStartEditPageCallback) aLambdaS19S2400000_12.l3;
            if (iStartEditPageCallback != null) {
                iStartEditPageCallback.onOutPermission(false);
            }
        } else {
            MemoriesLaunchServiceImpl memoriesLaunchServiceImpl = (MemoriesLaunchServiceImpl) aLambdaS19S2400000_12.l5;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS19S2400000_12.l2;
            final LaunchConfig launchConfig = (LaunchConfig) aLambdaS19S2400000_12.l4;
            String str = aLambdaS19S2400000_12.s0;
            String str2 = aLambdaS19S2400000_12.s1;
            final IStartEditPageCallback iStartEditPageCallback2 = (IStartEditPageCallback) aLambdaS19S2400000_12.l3;
            memoriesLaunchServiceImpl.getClass();
            BridgeCallback bridgeCallback = new BridgeCallback(launchConfig) { // from class: X.0L79
                public final C0LMB LIZ;

                @Override // com.ss.android.ugc.aweme.port.BridgeCallback
                public final EditBridgeCallback getEditCallback() {
                    return this.LIZ;
                }

                @Override // com.ss.android.ugc.aweme.port.BridgeCallback
                public final Map<String, String> appendMobExtra() {
                    return BridgeCallback.DefaultImpls.appendMobExtra(this);
                }

                @Override // com.ss.android.ugc.aweme.port.BridgeCallback
                public final void finishCall() {
                    IStartEditPageCallback iStartEditPageCallback3 = this.LIZIZ;
                    if (iStartEditPageCallback3 != null) {
                        iStartEditPageCallback3.onFinish();
                    }
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [X.0LMB] */
                {
                    this.LIZ = new EditBridgeCallback() { // from class: X.0LMB
                        @Override // com.ss.android.ugc.aweme.port.EditBridgeCallback
                        public final void onNavEditAction(boolean z) {
                            EditBridgeCallback.DefaultImpls.onNavEditAction(this, z);
                        }

                        @Override // com.ss.android.ugc.aweme.port.EditBridgeCallback
                        public final void onIntentAction(Intent intent) {
                            String activityTitle;
                            String enterMethod;
                            Integer type;
                            Intrinsics.checkNotNullParameter(intent, "intent");
                            EditBridgeCallback.DefaultImpls.onIntentAction(this, intent);
                            Long version = null;
                            MemoriesMobModel memoriesMobModel = new MemoriesMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                            LaunchConfig launchConfig2 = launchConfig;
                            memoriesMobModel.setMemoriesScene(launchConfig2.getScene());
                            Mob mob = launchConfig2.getMob();
                            if (mob != null) {
                                activityTitle = mob.getActivityTitle();
                            } else {
                                activityTitle = null;
                            }
                            memoriesMobModel.setActivityTitle(activityTitle);
                            Mob mob2 = launchConfig2.getMob();
                            if (mob2 != null) {
                                enterMethod = mob2.getEnterMethod();
                            } else {
                                enterMethod = null;
                            }
                            memoriesMobModel.setEnterMethod(enterMethod);
                            MemoriesInfo memoriesInfo = launchConfig2.getMemoriesInfo();
                            if (memoriesInfo != null) {
                                type = memoriesInfo.getType();
                            } else {
                                type = null;
                            }
                            memoriesMobModel.setType(type);
                            MemoriesInfo memoriesInfo2 = launchConfig2.getMemoriesInfo();
                            if (memoriesInfo2 != null) {
                                version = memoriesInfo2.getVersion();
                            }
                            memoriesMobModel.setVersion(version);
                            memoriesMobModel.setAwemeMementoCount(1);
                            intent.putExtra("memories_mob_model", (Parcelable) memoriesMobModel);
                        }
                    };
                }

                @Override // com.ss.android.ugc.aweme.port.BridgeCallback
                public final void LIZ(CameraComposer cameraComposer, Ref.ObjectRef editComposer, Ref.ObjectRef infiniEditComposer, PublishComposer publishComposer, AlbumComposer albumComposer, BizData bizData, CommonData commonData) {
                    Intrinsics.checkNotNullParameter(cameraComposer, "cameraComposer");
                    Intrinsics.checkNotNullParameter(editComposer, "editComposer");
                    Intrinsics.checkNotNullParameter(infiniEditComposer, "infiniEditComposer");
                    Intrinsics.checkNotNullParameter(publishComposer, "publishComposer");
                    Intrinsics.checkNotNullParameter(albumComposer, "albumComposer");
                    Intrinsics.checkNotNullParameter(bizData, "bizData");
                    Intrinsics.checkNotNullParameter(commonData, "commonData");
                    Anchor anchor = new Anchor(-1, null, null, null, null, null, null, true, null, AnchorInteractionType.ANCHOR_INTERACTION_TYPE_DEFAULT, new LinkedHashMap(), new LinkedHashMap());
                    anchor.setType(13056);
                    anchor.setTitle("往日回忆");
                    anchor.setContent("{}");
                    anchor.setIcon("https://lf3-static.bytednsdoc.com/obj/eden-cn/nulogeh7kyhdkl/past_memory_anchor_icon_test.png?x-resource-account=public");
                    anchor.setSource(3);
                    publishComposer.setAnchor(anchor);
                }
            };
            C2268221DjV.LIZ().LJJLIIJ();
            MemoriesComposerBridgeService.LIZ.startComposer(fragmentActivity, str, str2, bridgeCallback);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2400000_12(IStartEditPageCallback iStartEditPageCallback, MemoriesLaunchServiceImpl memoriesLaunchServiceImpl, FragmentActivity fragmentActivity, LaunchConfig launchConfig, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l3 = iStartEditPageCallback;
        this.l5 = memoriesLaunchServiceImpl;
        this.l2 = fragmentActivity;
        this.l4 = launchConfig;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S2400000_12(IComposerService iComposerService, IComposerService iComposerService2, String str, Ref.ObjectRef<IComposerToolsService.ICreativeToast> objectRef, SearchVideoEditorImpl searchVideoEditorImpl, Activity activity, String str2) {
        super(2);
        this.$t = str2;
        this.l3 = iComposerService;
        this.s0 = iComposerService2;
        this.l4 = str;
        this.l5 = objectRef;
        this.l2 = searchVideoEditorImpl;
        this.s1 = activity;
    }
}
