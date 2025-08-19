package com.ss.android.ugc.aweme.forward.service;

import X.C0G80;
import X.C1073230dvS;
import X.C1675690tbA;
import X.InterfaceC1067360dlz;
import X.InterfaceC1067380dm1;
import X.InterfaceC1073240dvT;
import X.InterfaceC1084320eDL;
import X.InterfaceC1673860tYD;
import X.InterfaceC763270Tq6;
import X.InterfaceC887950Yli;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.share.ShareLocalData;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.forward.api.ForwardApi;
import com.ss.android.ugc.aweme.forward.comment.component.ShareCommentToStoryModule;
import com.ss.android.ugc.aweme.forward.editdialog.QuickShareDialog;
import com.ss.android.ugc.aweme.forward.experiment.CommentShareJudgeFixSettings;
import com.ss.android.ugc.aweme.forward.experiment.ForwardAsStoryActionItemDesc;
import com.ss.android.ugc.aweme.forward.experiment.ForwardAsStoryActionItemDialogAction;
import com.ss.android.ugc.aweme.forward.model.UserDynamicList;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.ImageCommentStruct;
import com.ss.ugc.aweme.SharePostInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ForwardServiceImpl implements IForwardService {
    public static ForwardServiceImpl LJII() {
        return new ForwardServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC763270Tq6 LIZ() {
        return new InterfaceC763270Tq6() { // from class: X.0eSE
            @Override // X.InterfaceC763270Tq6
            public final QuickShareDialog LIZ(Context context, C763260Tq5 dialogConfig) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dialogConfig, "dialogConfig");
                return new QuickShareDialog(context, dialogConfig);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC1673860tYD LIZIZ() {
        return C1675690tbA.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC1067360dlz LIZJ() {
        return new InterfaceC1067360dlz() { // from class: X.0eDT
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0dIS] */
            @Override // X.InterfaceC1067360dlz
            public final C1049050dIS LJII() {
                return new AbstractC1038750d1q<C1049040dIR, C1049060dIT>() { // from class: X.0dIS
                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1049060dIT(new C1049040dIR(null));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1049060dIT viewModel = (C1049060dIT) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new ShareCommentToStoryModule(viewModel);
                    }
                };
            }

            @Override // X.InterfaceC1067360dlz
            public final String LIZJ() {
                Lazy lazy = ForwardAsStoryActionItemDesc.LIZ;
                return (String) ForwardAsStoryActionItemDesc.LIZ.getValue();
            }

            @Override // X.InterfaceC1067360dlz
            public final String LJFF() {
                Lazy lazy = ForwardAsStoryActionItemDialogAction.LIZ;
                return (String) ForwardAsStoryActionItemDialogAction.LIZ.getValue();
            }

            @Override // X.InterfaceC1067360dlz
            public final boolean LIZLLL(Aweme aweme) {
                return C1084410eDU.LIZ.LIZIZ(aweme, null);
            }

            public static boolean LJIIIIZZ(Aweme aweme) {
                ImageCommentStruct imageComemntStruct;
                String str;
                if (!C1093580eSH.LIZIZ.getCommonService().LJFF(aweme) || !((ArrayList) ShareHelper.LJ()).contains("share_to_story")) {
                    return false;
                }
                if (((Number) CommentShareJudgeFixSettings.LIZ.getValue()).intValue() != 1 && aweme != null && (imageComemntStruct = aweme.getImageComemntStruct()) != null && (str = imageComemntStruct.commentId) != null && str.length() != 0) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1067360dlz
            public final QuickShareDialog LJI(Context context, C763260Tq5 config) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                config.LJIILJJIL = true;
                config.LJIILL = true;
                return new QuickShareDialog(context, config);
            }

            @Override // X.InterfaceC1067360dlz
            public final boolean LIZIZ(Aweme aweme, Comment comment) {
                String cid;
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if (privacyPermissionService.LJFF(aweme) && !privacyPermissionService.LJJJJLI(aweme)) {
                    if ((LJIIIIZZ(aweme) || C21629519e6.LJJIJL(aweme)) && comment != null && Intrinsics.areEqual(C1044620dBJ.LJIIIIZZ(comment), AccountProxyService.userService().getCurUserId())) {
                        if (comment != null) {
                            cid = comment.getCid();
                        } else {
                            cid = null;
                        }
                        if (StringExtKt.isNotNullOrEmpty(cid)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x0045  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0072 A[PHI: r6
              0x0072: PHI (r6v1 boolean) = (r6v0 boolean), (r6v5 boolean) binds: [B:45:0x006f, B:24:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0076 A[PHI: r3 r6
              0x0076: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean), (r3v3 boolean) binds: [B:48:0x0073, B:27:0x0043, B:32:0x0055] A[DONT_GENERATE, DONT_INLINE]
              0x0076: PHI (r6v2 boolean) = (r6v1 boolean), (r6v4 boolean), (r6v4 boolean) binds: [B:48:0x0073, B:27:0x0043, B:32:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1067360dlz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1084430eDW LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r10, com.ss.android.ugc.aweme.comment.model.Comment r11) {
                /*
                    r9 = this;
                    X.0eDU r0 = X.C1084410eDU.LIZ
                    r4 = 0
                    X.0eDW r1 = r0.LIZ(r10, r4, r4)
                    boolean r0 = r1.LIZ
                    if (r0 != 0) goto Lc
                    return r1
                Lc:
                    if (r11 == 0) goto L7c
                    java.lang.String r0 = r11.getCid()
                L12:
                    r5 = 0
                    r2 = 1
                    if (r0 == 0) goto L7a
                    int r0 = r0.length()
                    if (r0 == 0) goto L7a
                    r0 = 0
                L1d:
                    r8 = r0 ^ 1
                    if (r11 == 0) goto L78
                    int r0 = r11.getStatus()
                    if (r0 == r2) goto L2e
                    int r1 = r11.getStatus()
                    r0 = 7
                    if (r1 != r0) goto L78
                L2e:
                    r7 = 1
                L2f:
                    if (r11 == 0) goto L6e
                    boolean r0 = X.C1044620dBJ.LJJI(r11)
                    if (r0 != r2) goto L6e
                    r6 = 1
                L38:
                    boolean r0 = X.C1044620dBJ.LJJIIJ(r11)
                    if (r0 != r2) goto L72
                    r3 = 1
                L3f:
                    com.ss.android.ugc.aweme.emoji.model.Emoji r0 = r11.getEmoji()
                    if (r0 == 0) goto L76
                    com.ss.android.ugc.aweme.emoji.model.Emoji r0 = r11.getEmoji()
                    if (r0 == 0) goto L6c
                    java.lang.String r1 = r0.getAnimateType()
                L4f:
                    java.lang.String r0 = "png"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L76
                    r0 = 1
                L58:
                    X.0eDW r2 = new X.0eDW
                    if (r8 == 0) goto L65
                    if (r7 == 0) goto L65
                    if (r6 != 0) goto L65
                    if (r3 != 0) goto L65
                    if (r0 != 0) goto L65
                    r5 = 1
                L65:
                    com.ss.android.ugc.aweme.forward.share.DisableReason r1 = com.ss.android.ugc.aweme.forward.share.DisableReason.INVALID_COMMENT
                    r0 = 4
                    r2.<init>(r5, r1, r4, r0)
                    return r2
                L6c:
                    r1 = r4
                    goto L4f
                L6e:
                    r6 = 0
                    if (r11 == 0) goto L72
                    goto L38
                L72:
                    r3 = 0
                    if (r11 == 0) goto L76
                    goto L3f
                L76:
                    r0 = 0
                    goto L58
                L78:
                    r7 = 0
                    goto L2f
                L7a:
                    r0 = 1
                    goto L1d
                L7c:
                    r0 = r4
                    goto L12
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1084400eDT.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.comment.model.Comment):X.0eDW");
            }

            @Override // X.InterfaceC1067360dlz
            public final boolean LJ(Aweme aweme, Comment comment) {
                String animateType;
                Emoji emoji;
                FriendsDailyUtils.INSTANCE.getClass();
                if (FriendsDailyUtils.LIZ()) {
                    return false;
                }
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if (!privacyPermissionService.LJFF(aweme) || privacyPermissionService.LJJJJLI(aweme) || !LJIIIIZZ(aweme) || comment == null) {
                    return false;
                }
                if ((comment.getStatus() != 1 && comment.getStatus() != 7) || C1044620dBJ.LJJI(comment) || C1044620dBJ.LJJIIJ(comment)) {
                    return false;
                }
                String cid = null;
                if (comment != null) {
                    if (comment.getEmoji() != null) {
                        if (comment != null && (emoji = comment.getEmoji()) != null) {
                            animateType = emoji.getAnimateType();
                        } else {
                            animateType = null;
                        }
                        if (!Intrinsics.areEqual(animateType, "png")) {
                            return false;
                        }
                    }
                    if (comment != null) {
                        cid = comment.getCid();
                    }
                }
                if (!StringExtKt.isNotNullOrEmpty(cid)) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC1084320eDL getCommonService() {
        return new InterfaceC1084320eDL() { // from class: X.0eSJ
            @Override // X.InterfaceC1084320eDL
            public final void LJI() {
            }

            @Override // X.InterfaceC1084320eDL
            public final boolean LJIIIIZZ() {
                return C1084420eDV.LIZ();
            }

            @Override // X.InterfaceC1084320eDL
            public final boolean LJ() {
                return !AccountProxyService.userService().getCurUser().isHasEverOver1KFans();
            }

            @Override // X.InterfaceC1084320eDL
            public final boolean LIZJ(OptionAction optionAction) {
                return optionAction instanceof C1093470eS6;
            }

            @Override // X.InterfaceC1084320eDL
            public final C1084430eDW LIZ(Aweme aweme) {
                return LJIIJ(aweme, false);
            }

            @Override // X.InterfaceC1084320eDL
            public final boolean LIZIZ(Aweme aweme) {
                SharePostInfo sharePostInfo;
                if (aweme == null || (sharePostInfo = aweme.sharePostInfo) == null || !sharePostInfo.needShareBackup || aweme.isNewShare == 0) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1084320eDL
            public final Aweme LIZLLL(Aweme aweme) {
                Object otherParam;
                if (C21629519e6.LJJIII(aweme)) {
                    Object obj = null;
                    if (aweme != null) {
                        otherParam = aweme.getOtherParam("key_param_share_again_in_dairy");
                    } else {
                        otherParam = null;
                    }
                    if (otherParam instanceof Boolean) {
                        obj = otherParam;
                    }
                    if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                        return aweme.sharePostOriginItem;
                    }
                    return aweme;
                }
                return aweme;
            }

            @Override // X.InterfaceC1084320eDL
            public final boolean LJFF(Aweme aweme) {
                C1084430eDW c1084430eDWLJIIIZ = LJIIIZ(aweme, false, false);
                C1084430eDW c1084430eDWLJIIJ = LJIIJ(aweme, true);
                if (c1084430eDWLJIIIZ.LIZ && !c1084430eDWLJIIJ.LIZ) {
                    String str = c1084430eDWLJIIJ.LIZJ;
                    if (str == null) {
                        str = "empty log";
                    }
                    EnsureManager.ensureNotReachHere(str);
                }
                if (ABManager.getInstance().getBooleanValue(true, "quick_share_unify_judge", 31744, false)) {
                    return LJIIJ(aweme, false).LIZ;
                }
                return LJIIIZ(aweme, false, false).LIZ;
            }

            @Override // X.InterfaceC1084320eDL
            public final String LJII(Aweme aweme) {
                User author;
                Aweme awemeLIZLLL = LIZLLL(aweme);
                if (awemeLIZLLL != null && !C21629519e6.LJJJJLL(awemeLIZLLL)) {
                    if (awemeLIZLLL.isAd()) {
                        return "广告暂不支持转发";
                    }
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    if (!privacyPermissionService.LIZ(awemeLIZLLL) && !privacyPermissionService.LJII(awemeLIZLLL) && !privacyPermissionService.LJJIJIIJIL(awemeLIZLLL) && !privacyPermissionService.LJIJI(awemeLIZLLL) && !privacyPermissionService.LJJIJIL(awemeLIZLLL) && !privacyPermissionService.LJIIJJI(awemeLIZLLL)) {
                        Integer num = awemeLIZLLL.itemShare;
                        if (num != null && num.intValue() == 1) {
                            return "作者已设置该作品不允许转发";
                        }
                        Integer num2 = awemeLIZLLL.itemShare;
                        if (num2 != null && num2.intValue() == 3 && ((author = awemeLIZLLL.getAuthor()) == null || author.getFollowStatus() != 2)) {
                            return "作者已设置该作品不允许转发";
                        }
                        Music music = awemeLIZLLL.getMusic();
                        if (music != null && music.getMusicStatus() == 0) {
                            return "该作品音频暂不支持转发";
                        }
                        return "该作品不支持转发";
                    }
                    return "作者已设置该作品不允许转发";
                }
                return "该作品不支持转发";
            }

            public final C1084430eDW LJIIJ(Aweme aweme, boolean z) {
                ShareLocalData shareLocalData;
                boolean z2 = false;
                if (C21629519e6.LJJIII(aweme)) {
                    Aweme aweme2 = null;
                    if (aweme != null) {
                        aweme2 = aweme.sharePostOriginItem;
                    }
                    C1084430eDW c1084430eDWLJIIIZ = LJIIIZ(aweme2, true, z);
                    if (c1084430eDWLJIIIZ.LIZ && aweme != null) {
                        aweme.putOtherParams("key_param_share_again_in_dairy", Boolean.TRUE);
                        Aweme aweme3 = aweme.sharePostOriginItem;
                        if (aweme3 != null && (shareLocalData = aweme3.getShareLocalData()) != null) {
                            shareLocalData.setDailyPhotosSharePos(C0L97.LIZJ(aweme));
                        }
                        Aweme aweme4 = aweme.sharePostOriginItem;
                        if (aweme4 != null) {
                            aweme4.putOtherParams("key_params_is_forward_origin", Boolean.TRUE);
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("put share again inner flag: ");
                    sb.append(c1084430eDWLJIIIZ);
                    sb.append(", originItem empty? ");
                    if (aweme == null || aweme.sharePostOriginItem == null) {
                        z2 = true;
                    }
                    sb.append(z2);
                    StringBuilderCache.release(sb);
                    return c1084430eDWLJIIIZ;
                }
                return LJIIIZ(aweme, false, false);
            }

            /* JADX WARN: Removed duplicated region for block: B:224:0x0410  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x00d2  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static X.C1084430eDW LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r32, boolean r33, boolean r34) {
                /*
                    Method dump skipped, instructions count: 1231
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1093600eSJ.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme, boolean, boolean):X.0eDW");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final IForwardPlayContinueService LIZLLL() {
        Map<String, Long> map = ForwardPlayContinueService.LIZIZ;
        return ForwardPlayContinueService.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC1067380dm1 LJFF() {
        return new InterfaceC1067380dm1() { // from class: X.0drm
            @Override // X.InterfaceC1067380dm1
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1067380dm1
            public final String LJIIIIZZ(Aweme aweme) {
                if (PhotosService.LIZIZ.LJJJ().isSlides(aweme)) {
                    if (aweme != null && !C1660490tCe.LJFF(aweme, aweme.photosCurPos)) {
                        return "image";
                    }
                    return UGCMonitor.TYPE_VIDEO;
                }
                if (C21629519e6.LJJIJ(aweme) || C21629519e6.LJJJIL(aweme)) {
                    return "image";
                }
                return UGCMonitor.TYPE_VIDEO;
            }

            @Override // X.InterfaceC1067380dm1
            public final Map<String, String> LJI(Aweme aweme) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (aweme != null) {
                    try {
                        if (aweme.isSharePost) {
                            linkedHashMap.put("is_share_to_story", ProfileManager.VERSION);
                            linkedHashMap.put("is_from_share", ProfileManager.VERSION);
                            if (C0L9E.LIZ(aweme)) {
                                linkedHashMap.put("from_third_app", ProfileManager.VERSION);
                                String strLIZIZ = C0L9E.LIZIZ(aweme);
                                if (!TextUtils.isEmpty(strLIZIZ)) {
                                    if (strLIZIZ == null) {
                                        strLIZIZ = "";
                                    }
                                    linkedHashMap.put("open_platform_client_key", strLIZIZ);
                                }
                            } else {
                                linkedHashMap.put("from_third_app", "0");
                            }
                        } else {
                            linkedHashMap.put("is_share_to_story", "0");
                            linkedHashMap.put("is_from_share", "0");
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return linkedHashMap;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.for1.ut.com79", "shsto3p", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return linkedHashMap;
            }

            @Override // X.InterfaceC1067380dm1
            public final HashMap<String, String> LJ(Aweme aweme, String str) {
                return C1070940drl.LIZJ(aweme, str);
            }

            @Override // X.InterfaceC1067380dm1
            public final HashMap LJIIJ(Aweme aweme, String str) {
                return C1070940drl.LIZ(aweme, str);
            }

            @Override // X.InterfaceC1067380dm1
            public final HashMap<String, String> LJII(Aweme aweme, String str) {
                return PoiServiceImpl.LLJJJJLIIL().LJLLI(aweme);
            }

            @Override // X.InterfaceC1067380dm1
            public final void LJIIJJI(Aweme aweme, String str) {
                C1070940drl.LIZLLL(str, aweme, "list", "click_repost_button", null);
            }

            @Override // X.InterfaceC1067380dm1
            public final void cacheMob(Context context, Map hashMap) {
                if (!(context instanceof Activity)) {
                    if (context instanceof ContextThemeWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    } else if (context == null) {
                        context = ActivityStack.getTopActivity();
                    } else {
                        context = null;
                    }
                }
                C1070960drn c1070960drnLIZ = C1070970dro.LIZ(context);
                if (c1070960drnLIZ != null) {
                    Intrinsics.checkNotNullParameter(hashMap, "hashMap");
                    ((LinkedHashMap) c1070960drnLIZ.a).clear();
                    c1070960drnLIZ.a.putAll(hashMap);
                }
            }

            @Override // X.InterfaceC1067380dm1
            public final EventJsonBuilder LIZLLL(EventJsonBuilder eventJsonBuilder, Aweme aweme, String str) {
                return C1070940drl.LIZIZ(eventJsonBuilder, aweme, str);
            }

            @Override // X.InterfaceC1067380dm1
            public final JSONObject LIZIZ(Aweme aweme, String str, JSONObject jSONObject) {
                return C1070940drl.LIZIZ(EventJsonBuilder.fromJSONObject(jSONObject), aweme, str).build();
            }

            @Override // X.InterfaceC1067380dm1
            public final EventJsonBuilder LIZ(EventJsonBuilder eventJsonBuilder, Aweme aweme, String str) {
                if (eventJsonBuilder == null) {
                    eventJsonBuilder = new EventJsonBuilder();
                }
                if (aweme != null) {
                    eventJsonBuilder.addValuePair("enter_from", str);
                    eventJsonBuilder.addValuePair("author_id", aweme.getAuthorUid());
                    eventJsonBuilder.addValuePair("request_id", C16EO.LJJIJ(aweme));
                }
                return eventJsonBuilder;
            }

            @Override // X.InterfaceC1067380dm1
            public final void LJFF(String str, Aweme aweme, boolean z, FeedLiveShareParams feedLiveShareParams) {
                C1070940drl.LJ(str, aweme, "list", "click_comment", false, z, feedLiveShareParams);
            }

            @Override // X.InterfaceC1067380dm1
            public final void LJIIIZ(String str, Aweme aweme, String str2, String str3, boolean z, boolean z2) {
                C1070940drl.LJ(str, aweme, str2, str3, z, z2, null);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC887950Yli LJI(InterfaceC1073240dvT view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1073230dvS c1073230dvS = new C1073230dvS();
        c1073230dvS.LJJ(view);
        c1073230dvS.bindModel(new C0G80<BaseResponse>() { // from class: X.0eSI
            @Override // X.C0G80
            public final boolean checkParams(Object... objArr) {
                if (objArr != null && objArr.length == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... objArr) {
                ForwardApi.LIZ.deleteForward((String) objArr[0]).continueWith(new C888750Yn0(this.mHandler, 0));
                return true;
            }
        });
        return c1073230dvS;
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final Task LJ(int i, String str, long j, String str2, long j2) {
        ForwardApi.RetrofitApi retrofitApi = ForwardApi.LIZ;
        Task<UserDynamicList> userForwardList = ForwardApi.LIZ.getUserForwardList(SimpleLocationHelper.isLocationEnabled() ? 1 : 0, str, str2, j, j2, i);
        Intrinsics.checkNotNullExpressionValue(userForwardList, "getForwardList(...)");
        return userForwardList;
    }
}
