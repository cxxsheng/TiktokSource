package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C12EV;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.miniapp.anchor.AnchorMob$Utils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VenusFeedsAnchorInfo extends BaseFeedsAnchor {
    public final Activity x;
    public final String y;

    /* JADX WARN: Removed duplicated region for block: B:52:0x00dc  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ() {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.VenusFeedsAnchorInfo.LJJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobAnchorClickRealImpl(java.lang.Integer r16) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.VenusFeedsAnchorInfo.mobAnchorClickRealImpl(java.lang.Integer):void");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        AwemeRawAd awemeRawAdLIZIZ;
        ExtraParams extraParamsBuild;
        String openUrl;
        String strValueOf;
        String strValueOf2;
        String schema;
        super.onClick(view);
        boolean zLJJJJL = CommonAdDataBaseUtils.LJJJJL(this.l);
        Aweme aweme = this.l;
        Long adId = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            if (!zLJJJJL) {
                ExtraParams.Builder builder = new ExtraParams.Builder();
                builder.enterFrom(this.y);
                builder.position("in_video_tag");
                builder.groupId(aweme2.getAid());
                builder.scene(MicroConstants.Scene.FEED_DETAIL);
                extraParamsBuild = builder.build();
            } else {
                ExtraParams.Builder builder2 = new ExtraParams.Builder();
                builder2.enterFrom("ad");
                builder2.position("ad_40001_dou+");
                builder2.groupId(aweme2.getAid());
                builder2.scene(MicroConstants.Scene.AD);
                extraParamsBuild = builder2.build();
            }
            AnchorInfo anchorInfo = aweme2.getAnchorInfo();
            if (anchorInfo != null && (openUrl = anchorInfo.getOpenUrl()) != null) {
                IMiniAppService service = MiniAppServiceProxy.inst().getService();
                String strLIZIZ = C12EV.LIZIZ(aweme2, openUrl);
                AnchorMob$Utils.LIZ.getClass();
                SchemaInfo.Builder builder3 = new SchemaInfo.Builder(AnchorMob$Utils.LIZIZ(aweme2, strLIZIZ));
                if (awemeRawAdLIZIZ != null) {
                    adId = awemeRawAdLIZIZ.getAdId();
                }
                String str = "";
                if (adId == null) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(awemeRawAdLIZIZ.getAdId());
                }
                builder3.bdpLogField("ad_id", strValueOf);
                if (awemeRawAdLIZIZ == null || awemeRawAdLIZIZ.getCreativeId() == null) {
                    strValueOf2 = "";
                } else {
                    strValueOf2 = String.valueOf(awemeRawAdLIZIZ.getCreativeId());
                }
                builder3.bdpLogField("cid", strValueOf2);
                if (zLJJJJL) {
                    builder3.bdpLogField("entrance_form", "ad_special");
                    builder3.bdpLogField("enter_from_merge", "ad_special");
                    builder3.bdpLogField("enter_position", "ad_40001_dou+");
                }
                SchemaInfo schemaInfoBuild = builder3.build();
                if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                    str = schema;
                }
                service.openMiniApp(this.x, str, extraParamsBuild);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VenusFeedsAnchorInfo(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
        if (TextUtils.isEmpty(str)) {
            this.y = "video_page";
        }
    }
}
