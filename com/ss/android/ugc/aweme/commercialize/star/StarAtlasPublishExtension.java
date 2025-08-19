package com.ss.android.ugc.aweme.commercialize.star;

import X.C029F;
import X.C029G;
import X.C1552100qNp;
import X.C16YH;
import X.C16YK;
import X.C16YM;
import X.C16YZ;
import X.C20834716Yc;
import X.C20837016Yz;
import X.C2249061Cth;
import X.InterfaceC537170KvI;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ILegacyService;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.ExtensionState;
import com.ss.android.ugc.aweme.services.publish.IAVMentionEditText;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.model.StarAtlasPublishModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class StarAtlasPublishExtension implements IAVPublishExtension<StarAtlasPublishModel>, IGroupPublishExtension.SubExtension {
    public C16YK a;
    public Function0<? extends IAVMentionEditText> b;
    public Context c;
    public ExtensionMisc d;
    public boolean e;
    public IGroupPublishExtension.SubExtensionCallback f;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "StarAtlasPublishExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final int getType() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void onShow(int i) {
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreateFinish() {
        IAVPublishExtension.DefaultImpls.onCreateFinish(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onResume() {
        IAVPublishExtension.DefaultImpls.onResume(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final StarAtlasPublishModel provideExtensionData() {
        return new StarAtlasPublishModel();
    }

    /* renamed from: com.ss.android.ugc.aweme.commercialize.star.StarAtlasPublishExtension$onCreate$1, reason: invalid class name */
    /* loaded from: classes31.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<IAVMentionEditText> {
        public AnonymousClass1(Object obj) {
            super(0, obj, AVPublishExtensionComponent.class, "mentionEditText", "mentionEditText()Lcom/ss/android/ugc/aweme/services/publish/IAVMentionEditText;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final IAVMentionEditText invoke() {
            return ((AVPublishExtensionComponent) this.receiver).mentionEditText();
        }
    }

    public final ExtensionMisc LIZ() {
        ExtensionMisc extensionMisc = this.d;
        if (extensionMisc != null) {
            return extensionMisc;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void hide() {
        IAVPublishExtension.DefaultImpls.hide(this);
        C16YK c16yk = this.a;
        if (c16yk != null) {
            c16yk.setVisibility(8);
        }
    }

    public final void LIZJ() {
        boolean z;
        String starTaskId;
        C16YK c16yk = this.a;
        if (c16yk != null && !c16yk.q) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        String string = null;
        if (z) {
            Context context = this.c;
            if (context != null) {
                string = context.getString(R.string.__res_0x7f1102f8);
            }
            UIUtils.displayToast(context, string);
            return;
        }
        C029F c029fLIZ = C029G.LIZ(C20834716Yc.LIZIZ);
        C16YK c16yk2 = this.a;
        if (c16yk2 != null) {
            lValueOf = Long.valueOf(c16yk2.getStarAtlasOrderId());
        }
        c029fLIZ.LIZ("order_id", String.valueOf(lValueOf));
        C16YK c16yk3 = this.a;
        if (c16yk3 == null || (starTaskId = c16yk3.getStarTaskId()) == null) {
            starTaskId = "";
        }
        c029fLIZ.LIZ("star_task_id", starTaskId);
        String string2 = c029fLIZ.LIZIZ().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(string2);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void show() {
        String eRoleKey;
        IAVPublishExtension.DefaultImpls.show(this);
        C16YK c16yk = this.a;
        if (c16yk != null) {
            c16yk.setVisibility(0);
        }
        if (!this.e) {
            this.e = true;
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", "publish_video");
                EnterpriseUserInfo enterpriseUserInfo = curUser.getEnterpriseUserInfo();
                if (enterpriseUserInfo != null) {
                    eRoleKey = enterpriseUserInfo.getERoleKey();
                } else {
                    eRoleKey = null;
                }
                eventMapBuilder.appendParam("identity", eRoleKey);
                eventMapBuilder.appendParam("is_star", 1 ^ (C20834716Yc.LIZ() ? 1 : 0));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_star_atlas_cell", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.star.StarAtlasPublishExtension", "com.ss.android.ugc.aweme.commercialize.star.StarAtlasPublishExtension", "logShowEvent", "()V", "0");
            }
        }
    }

    public final void LIZLLL() {
        ImageView iconRight;
        ExtensionMisc extensionMisc = LIZ();
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        C16YZ publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer();
        if (publishExtensionDataContainer != null) {
            CommerceModel commerceModel = publishExtensionDataContainer.getCommerceModel();
            if (commerceModel == null) {
                commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
            }
            Mission mission = commerceModel.getMission();
            if (mission != null) {
                mission.setId("");
                mission.setName("");
                mission.setType("");
            }
            commerceModel.setAddAnchor(false);
            commerceModel.setHasUserOperateAnchor(false);
            commerceModel.setAnchorType("");
            publishExtensionDataContainer.setCommerceModel(commerceModel);
        }
        C16YK c16yk = this.a;
        if (c16yk != null) {
            c16yk.setTitle(R.string.__res_0x7f11139e);
        }
        C16YK c16yk2 = this.a;
        if (c16yk2 != null) {
            c16yk2.setSubtitle(R.string.__res_0x7f1185b8);
        }
        C16YK c16yk3 = this.a;
        if (c16yk3 != null) {
            c16yk3.setEnabled(true);
        }
        C16YK c16yk4 = this.a;
        if (c16yk4 != null && (iconRight = c16yk4.getIconRight()) != null) {
            iconRight.setVisibility(0);
        }
        C16YK c16yk5 = this.a;
        if (c16yk5 != null) {
            c16yk5.setHasStarAtlasOrder(false);
            c16yk5.setStarAtlasOrderId(0L);
            c16yk5.w = "";
            c16yk5.getExtensionDataRepo().getWithStarAtlasOrderPoi().setValue(Boolean.FALSE);
        }
        C16YM.LIZ = null;
        C16YM.LIZIZ = false;
        C16YM.LIZJ = false;
        C16YM.LIZLLL = false;
        C16YM.LJ = false;
        MutableLiveData<Boolean> withStarAtlasMission = LIZ().getExtensionDataRepo().getWithStarAtlasMission();
        Boolean bool = Boolean.FALSE;
        withStarAtlasMission.postValue(bool);
        LIZ().getExtensionDataRepo().getWithStarAtlasOrderPoi().setValue(bool);
        LIZ().getExtensionDataRepo().getWithStarAtlasOrderGoods().setValue(bool);
        LIZ().getExtensionDataRepo().getWithStarAtlasOrderLink().setValue(bool);
        LIZ().getExtensionDataRepo().getWithStarAtlasAnchor().setValue(bool);
        LIZ().getExtensionDataRepo().getLinkState().setValue(bool);
        LIZ().getExtensionDataRepo().getGoodsState().setValue(bool);
        LIZ().getExtensionDataRepo().getLocationState().setValue(bool);
        LIZ().getExtensionDataRepo().getAnchorState().setValue(bool);
        LIZ().getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
        LIZ().getExtensionDataRepo().getEcAnchorState().setValue(bool);
        LIZ().getExtensionDataRepo().getRecordLinkAction().invoke();
        LIZ().getExtensionDataRepo().getResetLinkAction().invoke();
        LIZ().getExtensionDataRepo().getResetGoodsAction().invoke();
        LIZ().getExtensionDataRepo().getResetECCommonAnchorAction().invoke();
        LIZ().getExtensionDataRepo().getResetPoiAction().invoke();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void onClick(int i) {
        LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void setCallback(IGroupPublishExtension.SubExtensionCallback subExtensionCallback) {
        this.f = subExtensionCallback;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void bindIcon(ImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setImageResource(R.drawable.__res_0x7f081b81);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void bindSubTitle(TextView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setText(R.string.__res_0x7f1129a6);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void bindTitle(TextView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setText(R.string.__res_0x7f1129a7);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAsyncStarAtlas(C16YH c16yh) {
        AnchorTransData anchorTransData;
        Integer source;
        if (c16yh != null) {
            AnchorTransData anchorTransData2 = c16yh.LIZ;
            if ((anchorTransData2 == null || (source = anchorTransData2.getSource()) == null || source.intValue() != 6) && (anchorTransData = c16yh.LIZ) != null) {
                LIZIZ(new JSONObject(anchorTransData.getAnchorContent()).optString(MiPushMessage.KEY_EXTRA));
            }
        }
    }

    public final void LJ(CommerceModel commerceModel) {
        String id;
        String name;
        boolean zIsAssign;
        Mission mission = commerceModel.getMission();
        if (mission != null) {
            id = mission.getId();
        } else {
            id = null;
        }
        if (!TextUtils.isEmpty(id)) {
            C16YK c16yk = this.a;
            if (c16yk != null) {
                Mission mission2 = commerceModel.getMission();
                if (mission2 != null) {
                    zIsAssign = mission2.isAssign();
                } else {
                    zIsAssign = false;
                }
                c16yk.setEnabled(zIsAssign);
            }
            Mission mission3 = commerceModel.getMission();
            if (mission3 != null && !mission3.isAssign()) {
                C16YK c16yk2 = this.a;
                if (c16yk2 != null) {
                    c16yk2.setTitle(R.string.__res_0x7f1185ae);
                }
                C16YK c16yk3 = this.a;
                if (c16yk3 != null) {
                    c16yk3.LIZLLL();
                }
            }
            C16YK c16yk4 = this.a;
            if (c16yk4 != null) {
                Mission mission4 = commerceModel.getMission();
                if (mission4 == null || (name = mission4.getName()) == null) {
                    name = "";
                }
                c16yk4.setSubtitle(name);
            }
            MutableLiveData<Boolean> starAtlasExtension = LIZ().getExtensionDataRepo().getStarAtlasExtension();
            Boolean bool = Boolean.TRUE;
            starAtlasExtension.postValue(bool);
            LIZ().getExtensionDataRepo().getWithStarAtlasMission().postValue(bool);
        }
    }

    @Subscribe
    public final void onReceiveJsBridgeEvent(C1552100qNp c1552100qNp) {
        InterfaceC537170KvI interfaceC537170KvI;
        VideoBindMaterial videoBindMaterial;
        if (c1552100qNp == null) {
            return;
        }
        Object obj = c1552100qNp.LJ;
        BaseCommonJavaMethod.IReturn iReturn = null;
        if (obj instanceof InterfaceC537170KvI) {
            interfaceC537170KvI = (InterfaceC537170KvI) obj;
        } else {
            interfaceC537170KvI = null;
        }
        if (obj instanceof BaseCommonJavaMethod.IReturn) {
            iReturn = (BaseCommonJavaMethod.IReturn) obj;
        }
        if (Intrinsics.areEqual(c1552100qNp.LIZ, "starAtlasMissionPage")) {
            C16YZ publishExtensionDataContainer = LIZ().getPublishExtensionDataContainer();
            if (publishExtensionDataContainer != null && (videoBindMaterial = publishExtensionDataContainer.getVideoBindMaterial()) != null) {
                JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), videoBindMaterial);
                if (interfaceC537170KvI != null) {
                    interfaceC537170KvI.onRawSuccess(jSONObjectAnyToJSONObject);
                }
                if (iReturn != null) {
                    iReturn.onRawSuccess(jSONObjectAnyToJSONObject);
                    return;
                }
                return;
            }
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onFailed(0, "empty materials");
            }
            if (iReturn != null) {
                iReturn.onFailed(0, "empty materials");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        C16YZ publishExtensionDataContainer;
        CommerceModel commerceModel;
        ILegacyService iLegacyServiceLegacyService;
        AVChallenge recordChallenge;
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        C20837016Yz.LJFF("star_atlas_save_draft");
        ExtensionMisc extensionMisc = LIZ();
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        IExternalService.Companion companion = IExternalService.Companion;
        String str = null;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).legacyService().isFromCommerceChallengeWithNationalTask() && (publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer()) != null && (commerceModel = publishExtensionDataContainer.getCommerceModel()) != null) {
            if (commerceModel.getMission() == null) {
                commerceModel.setMission(new Mission(null, null, null, false, false, true, null));
            }
            Mission mission = commerceModel.getMission();
            if (mission != null) {
                String name = mission.getName();
                if (name == null || name.length() == 0) {
                    IExternalService orNull = companion.getOrNull();
                    if (orNull != null && (iLegacyServiceLegacyService = orNull.legacyService()) != null && (recordChallenge = iLegacyServiceLegacyService.getRecordChallenge()) != null) {
                        str = recordChallenge.challengeName;
                    }
                    mission.setName(str);
                }
                String type = mission.getType();
                if (type == null || type.length() == 0) {
                    mission.setType("3");
                }
                String id = mission.getId();
                if (id == null || id.length() == 0) {
                    mission.setId(commerceModel.getTaskId());
                }
            }
        }
    }

    public final void LIZIZ(String str) {
        String name;
        ImageView iconRight;
        boolean missionEditable;
        C20837016Yz.LJFF("handle_star_atlas_extra");
        if (str != null) {
            C20837016Yz.LJFF("handle_star_atlas_extra_has_extra");
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("mission_id");
            if (StringUtilsKt.isNonNullOrEmpty(strOptString)) {
                C20837016Yz.LJFF("handle_star_atlas_extra_has_mission_id");
                C16YZ publishExtensionDataContainer = LIZ().getPublishExtensionDataContainer();
                if (publishExtensionDataContainer != null) {
                    CommerceModel commerceModel = publishExtensionDataContainer.getCommerceModel();
                    if (commerceModel == null) {
                        commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
                    }
                    Mission mission = commerceModel.getMission();
                    if (mission == null) {
                        mission = new Mission(null, null, null, false, false, true, null);
                    }
                    commerceModel.setMission(mission);
                    Mission mission2 = commerceModel.getMission();
                    if (mission2 != null) {
                        mission2.setId(strOptString);
                    }
                    Mission mission3 = commerceModel.getMission();
                    if (mission3 != null) {
                        mission3.setName(jSONObject.optString("mission_name"));
                    }
                    Mission mission4 = commerceModel.getMission();
                    if (mission4 != null) {
                        mission4.setType(jSONObject.optString("mission_type"));
                    }
                    try {
                        String strOptString2 = jSONObject.optString("order_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        commerceModel.setStarAtlasOrderId(Long.parseLong(strOptString2));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sta8.sta98", "hstatlex", "java/lang/Exception", ProfileManager.VERSION);
                        commerceModel.setStarAtlasOrderId(0L);
                        C20837016Yz.LJFF("publish_get_star_atlas_order_id_error");
                    }
                    Mission mission5 = commerceModel.getMission();
                    if (mission5 != null) {
                        mission5.setMissionEditable(jSONObject.optBoolean("mission_editable", true));
                    }
                    C16YK c16yk = this.a;
                    if (c16yk != null) {
                        Mission mission6 = commerceModel.getMission();
                        if (mission6 != null) {
                            missionEditable = mission6.getMissionEditable();
                        } else {
                            missionEditable = false;
                        }
                        c16yk.setEnabled(missionEditable);
                    }
                    Mission mission7 = commerceModel.getMission();
                    if (mission7 != null && !mission7.getMissionEditable()) {
                        C16YK c16yk2 = this.a;
                        if (c16yk2 != null) {
                            c16yk2.setTitle(R.string.__res_0x7f1185ae);
                        }
                        C16YK c16yk3 = this.a;
                        if (c16yk3 != null && (iconRight = c16yk3.getIconRight()) != null) {
                            iconRight.setVisibility(4);
                        }
                    }
                    C16YK c16yk4 = this.a;
                    if (c16yk4 != null) {
                        Mission mission8 = commerceModel.getMission();
                        if (mission8 == null || (name = mission8.getName()) == null) {
                            name = "";
                        }
                        c16yk4.setSubtitle(name);
                    }
                    C16YK c16yk5 = this.a;
                    if (c16yk5 != null) {
                        c16yk5.setVisibility(0);
                    }
                    C16YK c16yk6 = this.a;
                    if (c16yk6 != null) {
                        c16yk6.setStarAtlasOrderId(commerceModel.getStarAtlasOrderId());
                    }
                    publishExtensionDataContainer.setCommerceModel(commerceModel);
                    LIZ().getExtensionDataRepo().getWithStarAtlasMission().postValue(Boolean.TRUE);
                }
                LIZ().getExtensionDataRepo().getStarAtlasExtension().postValue(Boolean.TRUE);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x017b A[Catch: Exception -> 0x0217, TryCatch #0 {Exception -> 0x0217, blocks: (B:5:0x001f, B:7:0x0029, B:9:0x0032, B:11:0x003a, B:13:0x0046, B:15:0x0056, B:17:0x005c, B:18:0x005f, B:24:0x0077, B:26:0x007f, B:28:0x0092, B:69:0x01b9, B:29:0x0097, B:31:0x009f, B:34:0x00ea, B:36:0x00f4, B:37:0x00f9, B:39:0x010a, B:40:0x011f, B:42:0x0128, B:43:0x0146, B:45:0x014c, B:46:0x0150, B:48:0x0156, B:50:0x015c, B:51:0x0160, B:53:0x0168, B:55:0x016e, B:56:0x0172, B:57:0x0175, B:59:0x017b, B:60:0x0182, B:62:0x018a, B:71:0x01c2, B:72:0x0205, B:74:0x020c, B:63:0x0195, B:66:0x019d, B:68:0x01a6, B:33:0x00a5, B:23:0x0070), top: B:85:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018a A[Catch: Exception -> 0x0217, TryCatch #0 {Exception -> 0x0217, blocks: (B:5:0x001f, B:7:0x0029, B:9:0x0032, B:11:0x003a, B:13:0x0046, B:15:0x0056, B:17:0x005c, B:18:0x005f, B:24:0x0077, B:26:0x007f, B:28:0x0092, B:69:0x01b9, B:29:0x0097, B:31:0x009f, B:34:0x00ea, B:36:0x00f4, B:37:0x00f9, B:39:0x010a, B:40:0x011f, B:42:0x0128, B:43:0x0146, B:45:0x014c, B:46:0x0150, B:48:0x0156, B:50:0x015c, B:51:0x0160, B:53:0x0168, B:55:0x016e, B:56:0x0172, B:57:0x0175, B:59:0x017b, B:60:0x0182, B:62:0x018a, B:71:0x01c2, B:72:0x0205, B:74:0x020c, B:63:0x0195, B:66:0x019d, B:68:0x01a6, B:33:0x00a5, B:23:0x0070), top: B:85:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0195 A[Catch: Exception -> 0x0217, TryCatch #0 {Exception -> 0x0217, blocks: (B:5:0x001f, B:7:0x0029, B:9:0x0032, B:11:0x003a, B:13:0x0046, B:15:0x0056, B:17:0x005c, B:18:0x005f, B:24:0x0077, B:26:0x007f, B:28:0x0092, B:69:0x01b9, B:29:0x0097, B:31:0x009f, B:34:0x00ea, B:36:0x00f4, B:37:0x00f9, B:39:0x010a, B:40:0x011f, B:42:0x0128, B:43:0x0146, B:45:0x014c, B:46:0x0150, B:48:0x0156, B:50:0x015c, B:51:0x0160, B:53:0x0168, B:55:0x016e, B:56:0x0172, B:57:0x0175, B:59:0x017b, B:60:0x0182, B:62:0x018a, B:71:0x01c2, B:72:0x0205, B:74:0x020c, B:63:0x0195, B:66:0x019d, B:68:0x01a6, B:33:0x00a5, B:23:0x0070), top: B:85:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019d A[Catch: Exception -> 0x0217, TryCatch #0 {Exception -> 0x0217, blocks: (B:5:0x001f, B:7:0x0029, B:9:0x0032, B:11:0x003a, B:13:0x0046, B:15:0x0056, B:17:0x005c, B:18:0x005f, B:24:0x0077, B:26:0x007f, B:28:0x0092, B:69:0x01b9, B:29:0x0097, B:31:0x009f, B:34:0x00ea, B:36:0x00f4, B:37:0x00f9, B:39:0x010a, B:40:0x011f, B:42:0x0128, B:43:0x0146, B:45:0x014c, B:46:0x0150, B:48:0x0156, B:50:0x015c, B:51:0x0160, B:53:0x0168, B:55:0x016e, B:56:0x0172, B:57:0x0175, B:59:0x017b, B:60:0x0182, B:62:0x018a, B:71:0x01c2, B:72:0x0205, B:74:0x020c, B:63:0x0195, B:66:0x019d, B:68:0x01a6, B:33:0x00a5, B:23:0x0070), top: B:85:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x020c A[Catch: Exception -> 0x0217, TRY_LEAVE, TryCatch #0 {Exception -> 0x0217, blocks: (B:5:0x001f, B:7:0x0029, B:9:0x0032, B:11:0x003a, B:13:0x0046, B:15:0x0056, B:17:0x005c, B:18:0x005f, B:24:0x0077, B:26:0x007f, B:28:0x0092, B:69:0x01b9, B:29:0x0097, B:31:0x009f, B:34:0x00ea, B:36:0x00f4, B:37:0x00f9, B:39:0x010a, B:40:0x011f, B:42:0x0128, B:43:0x0146, B:45:0x014c, B:46:0x0150, B:48:0x0156, B:50:0x015c, B:51:0x0160, B:53:0x0168, B:55:0x016e, B:56:0x0172, B:57:0x0175, B:59:0x017b, B:60:0x0182, B:62:0x018a, B:71:0x01c2, B:72:0x0205, B:74:0x020c, B:63:0x0195, B:66:0x019d, B:68:0x01a6, B:33:0x00a5, B:23:0x0070), top: B:85:0x001f }] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onJsBroacastReceiver(X.C895903Vi r49) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.star.StarAtlasPublishExtension.onJsBroacastReceiver(X.03Vi):void");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void updateViewState(ExtensionState state, boolean z) {
        float f;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.isAvailable() && (state.isSelected() || z)) {
            show();
        } else {
            hide();
        }
        boolean zIsEnable = state.isEnable();
        C16YK c16yk = this.a;
        if (c16yk != null) {
            c16yk.setEnable(zIsEnable);
        }
        C16YK c16yk2 = this.a;
        if (c16yk2 != null) {
            if (zIsEnable) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            c16yk2.setAlpha(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x03de  */
    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent r45, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer r46, android.os.Bundle r47, com.ss.android.ugc.aweme.services.publish.AVPublishContentType r48, com.ss.android.ugc.aweme.services.publish.PublishOutput r49, com.ss.android.ugc.aweme.services.publish.ExtensionMisc r50, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback r51) {
        /*
            Method dump skipped, instructions count: 1208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.star.StarAtlasPublishExtension.onCreate(com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer, android.os.Bundle, com.ss.android.ugc.aweme.services.publish.AVPublishContentType, com.ss.android.ugc.aweme.services.publish.PublishOutput, com.ss.android.ugc.aweme.services.publish.ExtensionMisc, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension$Callback):void");
    }
}
