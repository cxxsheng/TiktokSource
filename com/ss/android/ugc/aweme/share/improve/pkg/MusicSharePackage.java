package com.ss.android.ugc.aweme.share.improve.pkg;

import X.AbstractC20673315oG;
import X.C1069070dok;
import X.C1084580eDl;
import X.C1085200eEl;
import X.C1086170eGK;
import X.C1087670eIk;
import X.C1091770ePM;
import X.C1091790ePO;
import X.C1092180eQ1;
import X.C1094350eTW;
import X.C1094360eTX;
import X.C1094410eTc;
import X.C1HEQ;
import X.C20668215nR;
import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import X.C432510Gqs;
import X.InterfaceC1084240eDD;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.refactor.douyin.share.LinkShareChannelModel;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.share.QrCodeShareChannelModel;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.SimpleNewSharePanel;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.service.IShareFeedService;
import com.ss.android.ugc.aweme.share.service.SharePanelChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS71S2100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MusicSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int b = 0;
    public final Music a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicSharePackage(SharePackage.Builder builder, Music music) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(music, "music");
        this.a = music;
    }

    public static final class Companion {
        public static InterfaceC1094210eTI LIZ(IntentChannel intentChannel, Music music, MusicSharePackage musicSharePackage) {
            return C20668215nR.LIZ(1, intentChannel, new ALambdaS247S0300000_24(intentChannel, music, musicSharePackage, 57), new ALambdaS497S0200000_24(musicSharePackage, intentChannel, 148));
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x00e7  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage LIZIZ(com.ss.android.ugc.aweme.music.model.Music r5, android.content.Context r6, java.util.List r7, java.lang.String r8, java.lang.String r9) {
            /*
                java.lang.String r1 = "music"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r0 = "awemeList"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                com.ss.android.ugc.aweme.sharer.ui.SharePackage$Builder r2 = new com.ss.android.ugc.aweme.sharer.ui.SharePackage$Builder
                r2.<init>()
                r2.itemType(r1)
                java.lang.String r0 = r5.getMid()
                java.lang.String r4 = ""
                if (r0 != 0) goto L20
                r0 = r4
            L20:
                r2.LIZIZ = r0
                com.ss.android.ugc.aweme.base.share.ShareInfo r0 = r5.getShareInfo()
                r1 = 0
                if (r0 == 0) goto L2f
                java.lang.String r0 = r0.getShareTitle()
                if (r0 != 0) goto L30
            L2f:
                r0 = r4
            L30:
                r2.LIZJ = r0
                com.ss.android.ugc.aweme.base.share.ShareInfo r0 = r5.getShareInfo()
                if (r0 == 0) goto L3e
                java.lang.String r0 = r0.getShareWeiboDesc()
                if (r0 != 0) goto L3f
            L3e:
                r0 = r4
            L3f:
                r2.LIZLLL = r0
                com.ss.android.ugc.aweme.base.share.ShareInfo r0 = r5.getShareInfo()
                if (r0 == 0) goto L4b
                java.lang.String r1 = r0.getShareUrl()
            L4b:
                java.lang.String r0 = X.C1280360jJX.LIZ(r1)
                if (r0 != 0) goto L52
                r0 = r4
            L52:
                r2.LJ = r0
                com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage r3 = new com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage
                r3.<init>(r2, r5)
                android.os.Bundle r2 = r3.getExtras()
                r0 = 2131820557(0x7f11000d, float:1.9273832E38)
                java.lang.String r1 = r6.getString(r0)
                java.lang.String r0 = "app_name"
                r2.putString(r0, r1)
                com.ss.android.ugc.aweme.base.model.UrlModel r0 = r5.getCoverThumb()
                if (r0 == 0) goto L7e
                java.util.List r0 = r0.getUrlList()
                if (r0 == 0) goto L7e
                java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                java.lang.String r0 = (java.lang.String) r0
                if (r0 == 0) goto L7e
                r4 = r0
            L7e:
                java.lang.String r0 = "thumb_url"
                r2.putString(r0, r4)
                java.lang.String r1 = "video_cover"
                com.ss.android.ugc.aweme.base.model.UrlModel r0 = r5.getCoverMedium()
                r2.putSerializable(r1, r0)
                java.lang.String r1 = "music_id"
                java.lang.String r0 = r5.getMid()
                r2.putString(r1, r0)
                java.lang.String r0 = "process_id"
                r2.putString(r0, r8)
                java.lang.String r1 = "music_name"
                java.lang.String r0 = r5.getMusicName()
                r2.putString(r1, r0)
                java.lang.String r1 = "enter_from"
                java.lang.String r0 = "single_song"
                r2.putString(r1, r0)
                java.lang.String r1 = "user_count"
                int r0 = r5.getUserCount()
                r2.putInt(r1, r0)
                java.lang.String r1 = "cover_thumb"
                com.ss.android.ugc.aweme.base.model.UrlModel r0 = r5.getCoverThumb()
                r2.putSerializable(r1, r0)
                java.lang.String r1 = "panel_name"
                java.lang.String r0 = "share_2row_panel"
                r2.putString(r1, r0)
                java.lang.String r1 = "schema_type"
                java.lang.String r0 = "3"
                r2.putString(r1, r0)
                com.ss.android.ugc.aweme.base.share.ShareInfo r0 = r5.getShareInfo()
                if (r0 == 0) goto Le7
                int r0 = r0.getBoolPersist()
                r1 = 1
                if (r0 != r1) goto Le7
            Ld7:
                java.lang.String r0 = "bool_persist"
                r2.putBoolean(r0, r1)
                java.lang.String r0 = "aweme_cover_list"
                X.C1326150kVO.LIZJ(r2, r0, r7)
                java.lang.String r0 = "from_group_id"
                r2.putString(r0, r9)
                return r3
            Le7:
                r1 = 0
                goto Ld7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage.Companion.LIZIZ(com.ss.android.ugc.aweme.music.model.Music, android.content.Context, java.util.List, java.lang.String, java.lang.String):com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage");
        }

        /* JADX WARN: Type inference failed for: r0v26, types: [T, kotlin.Unit] */
        @JvmStatic
        public static void LIZJ(Activity activity, Music music, final C1094410eTc listener, List list, String str, String str2, String str3, Function0 function0) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (music != null && music.getShareInfo() != null) {
                if (list == null) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                MusicSharePackage musicSharePackageLIZIZ = LIZIZ(music, activity, list, str, str2);
                musicSharePackageLIZIZ.getExtras().putString("enter_from", "single_song");
                C1091770ePM c1091770ePM = new C1091770ePM(activity, musicSharePackageLIZIZ, C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage$Companion$shareMusicUseSimpleStyle$sharePanelListener$1
                    @Override // X.InterfaceC1084240eDD
                    public final void LIZ(Context context, SharePackage sharePackage) {
                        C1091790ePO.LIZ(sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZIZ(Context context, SharePackage sharePackage) {
                        C1091790ePO.LIZJ(sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                        C1091790ePO.LIZIZ(this, sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void onChannelShare(final String channelKey, boolean z, SharePackage sharePackage, Context context) {
                        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("shareSticker onChannelShare channelKey ");
                        sb.append(channelKey);
                        sb.append(" success ");
                        sb.append(z);
                        ToolsLogUtil.d(c432510Gqs, StringBuilderCache.release(sb));
                        listener.LIZJ(new InterfaceC1094210eTI() { // from class: com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage$Companion$shareMusicUseSimpleStyle$sharePanelListener$1$onChannelShare$1
                            @Override // X.InterfaceC1094210eTI
                            public final boolean LIZIZ(C20673215oF content, Context context2) {
                                Intrinsics.checkNotNullParameter(content, "content");
                                Intrinsics.checkNotNullParameter(context2, "context");
                                return false;
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final int LIZLLL() {
                                return -1;
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final boolean LJI(Context context2, AbstractC20673315oG content) {
                                Intrinsics.checkNotNullParameter(content, "content");
                                Intrinsics.checkNotNullParameter(context2, "context");
                                return false;
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final int LJIIJ() {
                                return -1;
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final boolean LJIIJJI(C20693115rS content, Context context2) {
                                Intrinsics.checkNotNullParameter(content, "content");
                                Intrinsics.checkNotNullParameter(context2, "context");
                                return false;
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final float LJIIL() {
                                return 0.34f;
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final boolean LJIILIIL(C20693015rR content, Context context2) {
                                Intrinsics.checkNotNullParameter(content, "content");
                                Intrinsics.checkNotNullParameter(context2, "context");
                                return false;
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final String label() {
                                return "";
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final boolean s2() {
                                return false;
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final String key() {
                                return channelKey;
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final String LJIIIZ(Context context2) {
                                Intrinsics.checkNotNullParameter(context2, "context");
                                return "";
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final boolean isInstalled(Context context2) {
                                Intrinsics.checkNotNullParameter(context2, "context");
                                return true;
                            }

                            @Override // X.InterfaceC1094210eTI
                            public final void LJII(boolean z2, RemoteImageView remoteImageView) {
                                C1092180eQ1.LIZ(this, remoteImageView, z2);
                            }
                        }, z, sharePackage, context);
                    }
                }, null, 3));
                c1091770ePM.LJ = 3;
                IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
                if (function0 != null) {
                    final C1084580eDl c1084580eDl = new C1084580eDl(function0, new ALambdaS71S2100000_24(str3, str2, music, 2));
                    ((ArrayList) c1091770ePM.LJIIIZ).add(new AdapterChannelModel(c1084580eDl) { // from class: com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage$Companion$shareMusicUseSimpleStyle$build$1$1
                        @Override // com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel, X.InterfaceC1088310eJm
                        public final C1HEQ getIcon() {
                            return new C1HEQ("default", R.drawable.__res_0x7f0830a4, R.drawable.__res_0x7f0830a4);
                        }

                        @Override // com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel, com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
                        public final C1085200eEl LJIJJLI() {
                            String strLJIJJ = FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIJJ();
                            if (strLJIJJ.length() == 0) {
                                strLJIJJ = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f118125);
                                Intrinsics.checkNotNullExpressionValue(strLJIJJ, "getString(...)");
                            }
                            return new C1085200eEl(strLJIJJ, "default");
                        }
                    });
                }
                Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
                ShareLinkParams shareLinkParamsLIZ = C1094360eTX.LIZ(c1091770ePM.LJ);
                if (shareLinkParamsLIZ == null) {
                    shareLinkParamsLIZ = new ShareLinkParams();
                }
                c1091770ePM.LIZ(new LinkShareChannelModel(shareLinkParamsLIZ));
                ShareChannelModel shareChannelModelLIZJ = iShareFeedServiceLJJI.LIZJ(SharePanelChannelKey.ChatMerge.getValue());
                if (shareChannelModelLIZJ != null) {
                    c1091770ePM.LIZ(shareChannelModelLIZJ);
                }
                ShareChannelModel shareChannelModelLIZJ2 = iShareFeedServiceLJJI.LIZJ(SharePanelChannelKey.CreateGroupShare.getValue());
                if (shareChannelModelLIZJ2 != null) {
                    c1091770ePM.LIZ(shareChannelModelLIZJ2);
                }
                Lazy<Map<String, String>> lazy2 = QrCodeSharePlatformAction.f;
                c1091770ePM.LIZ(new QrCodeShareChannelModel(C1094350eTW.LIZ(c1091770ePM.LJ)));
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    if (!Intrinsics.areEqual(music.getOwnerId(), AccountProxyService.userService().getCurUserId())) {
                        final C1086170eGK c1086170eGK = new C1086170eGK(music);
                        c1091770ePM.LIZ(new AdapterChannelModel(c1086170eGK) { // from class: com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage$Companion$shareMusicUseSimpleStyle$build$1$5$2$1
                            @Override // com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel, X.InterfaceC1088310eJm
                            public final C1HEQ getIcon() {
                                return new C1HEQ("default", R.drawable.__res_0x7f083371, R.drawable.__res_0x7f083370);
                            }

                            @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
                            public final C1HEQ LIZLLL() {
                                return new C1HEQ("default", R.drawable.__res_0x7f083014, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
                            }

                            @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
                            public final C1HEQ LJIJJ() {
                                return new C1HEQ("default", R.drawable.__res_0x7f083011, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
                            }
                        });
                    }
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                new SimpleNewSharePanel(c1091770ePM).LIZ(AFLambdaS382S0000000_24.get$arr$(131));
            }
        }
    }
}
