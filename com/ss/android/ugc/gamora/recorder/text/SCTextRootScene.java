package com.ss.android.ugc.gamora.recorder.text;

import X.AbstractC2274071Dsw;
import X.C0RXU;
import X.C0RXV;
import X.C1339120kqJ;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C701330RWe;
import X.C701580RXd;
import X.C701690RXo;
import X.C702220RZp;
import X.C702680RaZ;
import X.InterfaceC497700JWz;
import X.InterfaceC693700R2v;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.live.LiveTabMobHelper;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import com.ss.ugc.aweme.creative.PublishModel;
import com.tt.appbrandimpl.PublishExtra;
import java.io.Serializable;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SCTextRootScene extends AbstractC2274071Dsw implements InterfaceC693700R2v {
    public RecordTextInputUIComponent h;
    public final int i;
    public ShortVideoContext j;
    public final Lazy k;

    @Override // X.AbstractC2274071Dsw
    public final SCreationPageTag LLJJJ() {
        return SCreationPageTag.TEXT;
    }

    public final Intent LLLIIIIL() {
        return (Intent) this.k.getValue();
    }

    public SCTextRootScene() {
        LLL(AFLambdaS408S0000000_49.get$arr$(58));
        this.i = View.generateViewId();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1285));
    }

    @Override // X.AbstractC2274071Dsw, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        String shootWay;
        String str;
        String shootWay2;
        EditReportModel editReportModel;
        MicroAppModel microAppModel;
        String strValueOf;
        PublishModel publishModel;
        PublishModel publishModel2;
        GrootStickerModel grootStickerModel;
        PublishExternalModel publishExternalModel;
        String shootWay3;
        ShortVideoContext shortVideoContext;
        CommerceModel commerceModel;
        CommerceModel commerceModel2;
        Mission mission;
        CommerceModel commerceModel3;
        ShortVideoContext shortVideoContext2;
        EditReportModel editReportModel2;
        ShortVideoContext shortVideoContext3;
        String extra;
        ShortVideoContext shortVideoContext4;
        CommerceModel commerceModel4;
        CommerceModel commerceModel5;
        Mission mission2;
        CommerceModel commerceModel6;
        CommerceModel commerceModel7;
        Anchor anchor;
        ShortVideoContext shortVideoContext5;
        CommerceModel commerceModel8;
        ShortVideoContext shortVideoContext6;
        CommerceModel commerceModel9;
        CommerceModel commerceModel10;
        Mission mission3;
        CommerceModel commerceModel11;
        EditReportModel editReportModel3;
        EditReportModel editReportModel4;
        ShortVideoContext shortVideoContext7;
        ShortVideoContext shortVideoContext8;
        boolean z;
        super.onActivityCreated(bundle);
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("save_state_short_video_context");
            if (parcelable instanceof ShortVideoContext) {
                shortVideoContext8 = (ShortVideoContext) parcelable;
            } else {
                shortVideoContext8 = null;
            }
            this.j = shortVideoContext8;
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initData with outState,shortVideoContext is NULL:");
            if (this.j == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        }
        if (this.j == null) {
            if ((C2268221DjV.LIZ() == null || C2268221DjV.LIZIZ() == null) && C2317371Fga.LJJIII == null) {
                C1G59.LJI(C1339120kqJ.LIZIZ, "AVEnv still not initialized after try to re-init");
            }
            C2268221DjV.LIZ().LJJJJLL().initVESDK();
            ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(LLLIIIIL());
            this.j = shortVideoContextLIZIZ;
            if (TextUtils.isEmpty(shortVideoContextLIZIZ.F) && (shortVideoContext7 = this.j) != null) {
                shortVideoContext7.LJJJJZI(UUID.randomUUID().toString());
            }
            ShortVideoContext shortVideoContext9 = this.j;
            if (shortVideoContext9 != null) {
                shortVideoContext9.f12357Y = C702680RaZ.LIZIZ(LLLIIIIL());
            }
            C701690RXo c701690RXoLJ = C701690RXo.LJ();
            ShortVideoContext shortVideoContext10 = this.j;
            if (shortVideoContext10 != null && (editReportModel4 = shortVideoContext10.getEditReportModel()) != null) {
                shootWay = editReportModel4.getShootWay();
            } else {
                shootWay = null;
            }
            c701690RXoLJ.LJI = shootWay;
            ShortVideoContext shortVideoContext11 = this.j;
            if (shortVideoContext11 == null || (str = shortVideoContext11.F) == null) {
                str = "";
            }
            C0RXV.LJIIIIZZ(str);
            ShortVideoContext shortVideoContext12 = this.j;
            if (shortVideoContext12 != null && (editReportModel3 = shortVideoContext12.getEditReportModel()) != null) {
                editReportModel3.recordLoginStatus(CreativeLoginDSLKt.LJFF());
            }
            ShortVideoContext shortVideoContext13 = this.j;
            if (shortVideoContext13 != null) {
                shortVideoContext13.L0 = C702680RaZ.LIZLLL(LLLIIIIL());
            }
            String stringExtra = LLLIIIIL().getStringExtra("task_id");
            boolean z2 = !TextUtils.isEmpty(LLLIIIIL().getStringExtra("star_atlas_object"));
            if (!TextUtils.isEmpty(stringExtra)) {
                ShortVideoContext shortVideoContext14 = this.j;
                if (shortVideoContext14 != null) {
                    shortVideoContext14.L0 = C2317371Fga.LJIIJJI.updateNationalTaskIdFromChallenge(shortVideoContext14.L0, stringExtra);
                }
                ShortVideoContext shortVideoContext15 = this.j;
                if (shortVideoContext15 != null && shortVideoContext15.L0 != null && C702220RZp.LJ(C701580RXd.LIZ) != null) {
                    ShortVideoContext shortVideoContext16 = this.j;
                    if ((shortVideoContext16 == null || (commerceModel11 = shortVideoContext16.L0) == null || commerceModel11.getMission() == null) && (shortVideoContext6 = this.j) != null && (commerceModel9 = shortVideoContext6.L0) != null) {
                        commerceModel9.setMission(new Mission(null, null, null, false, false, true, null));
                    }
                    ShortVideoContext shortVideoContext17 = this.j;
                    if (shortVideoContext17 != null && (commerceModel10 = shortVideoContext17.L0) != null && (mission3 = commerceModel10.getMission()) != null) {
                        mission3.setNationalTaskType(C702220RZp.LJ(C701580RXd.LIZ));
                    }
                }
                ShortVideoContext shortVideoContext18 = this.j;
                if (shortVideoContext18 != null && (commerceModel7 = shortVideoContext18.L0) != null && (anchor = commerceModel7.getAnchor()) != null && anchor.getType() == 2 && (shortVideoContext5 = this.j) != null && (commerceModel8 = shortVideoContext5.L0) != null) {
                    commerceModel8.setHasPoiAnchor(Boolean.TRUE);
                }
            } else {
                ShortVideoContext shortVideoContext19 = this.j;
                if (shortVideoContext19 != null && (editReportModel = shortVideoContext19.getEditReportModel()) != null) {
                    shootWay2 = editReportModel.getShootWay();
                } else {
                    shootWay2 = null;
                }
                if (!TextUtils.equals(shootWay2, "star_atlas") && !z2) {
                    C701690RXo.LJ().LJFF = null;
                }
            }
            String stringExtra2 = LLLIIIIL().getStringExtra("challenge_task_name");
            LiveTabMobHelper.LIZLLL = LLLIIIIL().getLongExtra("extra_start_record_time", 0L);
            ShortVideoContext shortVideoContext20 = this.j;
            if (shortVideoContext20 != null && shortVideoContext20.L0 != null && !TextUtils.isEmpty(stringExtra2)) {
                ShortVideoContext shortVideoContext21 = this.j;
                if ((shortVideoContext21 == null || (commerceModel6 = shortVideoContext21.L0) == null || commerceModel6.getMission() == null) && (shortVideoContext4 = this.j) != null && (commerceModel4 = shortVideoContext4.L0) != null) {
                    commerceModel4.setMission(new Mission(null, null, null, false, false, true, null));
                }
                ShortVideoContext shortVideoContext22 = this.j;
                if (shortVideoContext22 != null && (commerceModel5 = shortVideoContext22.L0) != null && (mission2 = commerceModel5.getMission()) != null) {
                    mission2.setName(stringExtra2);
                }
            }
            Serializable serializableExtra = LLLIIIIL().getSerializableExtra("micro_app_info");
            if (serializableExtra instanceof MicroAppModel) {
                microAppModel = (MicroAppModel) serializableExtra;
            } else {
                microAppModel = null;
            }
            Intent intentLLLIIIIL = LLLIIIIL();
            if (intentLLLIIIIL != null && intentLLLIIIIL.getSerializableExtra("micro_app_info") != null) {
                Gson gson = C2317371Fga.LIZIZ;
                if (microAppModel != null) {
                    extra = microAppModel.getExtra();
                } else {
                    extra = null;
                }
                PublishExtra publishExtra = (PublishExtra) GsonProtectorUtils.fromJson(gson, extra, PublishExtra.class);
                ShortVideoContext shortVideoContext23 = this.j;
                if (shortVideoContext23 != null) {
                    shortVideoContext23.L0 = C2317371Fga.LJIIJJI.updateMissionInfo(shortVideoContext23.L0, publishExtra.missionId, publishExtra.missionName, publishExtra.missionType, publishExtra.starAtlasExtra);
                }
            }
            String stringExtra3 = LLLIIIIL().getStringExtra("star_atlas_object");
            if (!TextUtils.isEmpty(stringExtra3) && (shortVideoContext3 = this.j) != null) {
                InterfaceC497700JWz interfaceC497700JWz = C2317371Fga.LJIIJJI;
                shortVideoContext3.L0 = interfaceC497700JWz.updateStarAtlasOuter(shortVideoContext3.L0, stringExtra3, interfaceC497700JWz.getMissionParams(LLLIIIIL()));
            }
            AVNationalTask aVNationalTask = C701690RXo.LJ().LIZLLL;
            if (aVNationalTask != null) {
                ShortVideoContext shortVideoContext24 = this.j;
                if (shortVideoContext24 != null) {
                    shortVideoContext24.L0 = C2317371Fga.LJIIJJI.updateMissionInfo(shortVideoContext24.L0, aVNationalTask.getMissionId(), aVNationalTask.getMissionName(), aVNationalTask.getMissionType(), aVNationalTask.getStarAtlasExtra());
                }
                ShortVideoContext shortVideoContext25 = this.j;
                if (shortVideoContext25 != null && (editReportModel2 = shortVideoContext25.getEditReportModel()) != null) {
                    shootWay3 = editReportModel2.getShootWay();
                } else {
                    shootWay3 = null;
                }
                if (TextUtils.equals(shootWay3, "task_platform") && (shortVideoContext2 = this.j) != null) {
                    shortVideoContext2.L0 = C2317371Fga.LJIIJJI.updateExcludeCustomStickerEntrance(shortVideoContext2.L0, true, aVNationalTask);
                }
                ShortVideoContext shortVideoContext26 = this.j;
                if (shortVideoContext26 != null && shortVideoContext26.L0 != null && aVNationalTask.getTaskType() != null) {
                    ShortVideoContext shortVideoContext27 = this.j;
                    if ((shortVideoContext27 == null || (commerceModel3 = shortVideoContext27.L0) == null || commerceModel3.getMission() == null) && (shortVideoContext = this.j) != null && (commerceModel = shortVideoContext.L0) != null) {
                        commerceModel.setMission(new Mission(null, null, null, false, false, true, null));
                    }
                    ShortVideoContext shortVideoContext28 = this.j;
                    if (shortVideoContext28 != null && (commerceModel2 = shortVideoContext28.L0) != null && (mission = commerceModel2.getMission()) != null) {
                        mission.setNationalTaskType(aVNationalTask.getTaskType());
                    }
                }
            }
            ShortVideoContext shortVideoContext29 = this.j;
            if (shortVideoContext29 != null) {
                shortVideoContext29.j5 = (PublishExternalModel) LLLIIIIL().getParcelableExtra("EXTRA_PUBLISH_EXTERNAL_MODEL");
            }
            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PublishExternalModel:");
            ShortVideoContext shortVideoContext30 = this.j;
            if (shortVideoContext30 != null && shortVideoContext30.j5 != null) {
                if (shortVideoContext30 != null) {
                    publishExternalModel = shortVideoContext30.j5;
                } else {
                    publishExternalModel = null;
                }
                strValueOf = String.valueOf(publishExternalModel);
            } else {
                strValueOf = "null";
            }
            sb2.append(strValueOf);
            C1G59.LIZJ(c1339120kqJ2, StringBuilderCache.release(sb2));
            ShortVideoContext shortVideoContext31 = this.j;
            if (shortVideoContext31 != null) {
                shortVideoContext31.k5 = C702680RaZ.LJFF(LLLIIIIL());
            }
            ShortVideoContext shortVideoContext32 = this.j;
            if (shortVideoContext32 != null) {
                String stringExtra4 = LLLIIIIL().getStringExtra("music_origin");
                if (stringExtra4 == null) {
                    stringExtra4 = "original";
                }
                shortVideoContext32.g = stringExtra4;
            }
            C701330RWe.LJIJ(this.j);
            ShortVideoContext shortVideoContext33 = this.j;
            if (shortVideoContext33 != null) {
                shortVideoContext33.q4 = LLLIIIIL().getBooleanExtra("enter_from_sing_song_and_is_image_beat", false);
            }
            ShortVideoContext shortVideoContext34 = this.j;
            if (shortVideoContext34 != null) {
                Serializable serializableExtra2 = LLLIIIIL().getSerializableExtra("groot_sticker_model");
                if (serializableExtra2 instanceof GrootStickerModel) {
                    grootStickerModel = (GrootStickerModel) serializableExtra2;
                } else {
                    grootStickerModel = null;
                }
                shortVideoContext34.Y5 = grootStickerModel;
            }
            ShortVideoContext shortVideoContext35 = this.j;
            if (shortVideoContext35 != null && (publishModel2 = shortVideoContext35.getPublishModel()) != null) {
                publishModel2.setRelationTag(Integer.valueOf(LLLIIIIL().getIntExtra("relation_tag", 0)));
            }
            ShortVideoContext shortVideoContext36 = this.j;
            if (shortVideoContext36 != null && (publishModel = shortVideoContext36.getPublishModel()) != null) {
                publishModel.setFamiliar(Boolean.valueOf(LLLIIIIL().getBooleanExtra("is_familiar", false)));
            }
        }
        C2274291DtI.LIZIZ(this, false, new ALambdaS900S0100000_16(this, 1364), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS900S0100000_16(this, 1365));
        RecordTextInputUIComponent recordTextInputUIComponent = this.h;
        if (recordTextInputUIComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordTextApi");
            recordTextInputUIComponent = null;
        }
        recordTextInputUIComponent.Jn0(this, this.i);
        RecordTextInputUIComponent recordTextInputUIComponent2 = this.h;
        if (recordTextInputUIComponent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordTextApi");
            recordTextInputUIComponent2 = null;
        }
        recordTextInputUIComponent2.LJJLIIIIJ(true);
    }

    @Override // X.AbstractC2274071Dsw, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        FrameLayout frameLayout = new FrameLayout(container.getContext());
        frameLayout.setId(this.i);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.gamora.recorder.text.SCTextRootScene.onCreateView()");
        return frameLayout;
    }
}
