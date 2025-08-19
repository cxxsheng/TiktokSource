package com.ss.android.ugc.aweme.interaction.service;

import X.C1065490diy;
import X.C1066860dlB;
import X.C1384210m12;
import X.C19446310vq;
import X.C1D31;
import X.InterfaceC1053450dPY;
import X.InterfaceC1065500diz;
import X.InterfaceC1383690m0C;
import X.InterfaceC1384310m1C;
import X.InterfaceC19445010vd;
import X.InterfaceC20351914dW;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.following.ui.view.CustomBgFollowUserBtn;
import com.ss.android.ugc.aweme.interaction.api.service.IInteractionService;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.interaction.api.service.TagScene;
import com.ss.android.ugc.aweme.interaction.api.waterfall.IWaterfallInteractionService;
import com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedDiggCommentModule;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedInteractionCommentModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.FeedLargeFontServiceImpl;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class InteractionServiceImpl implements IInteractionService {
    public static volatile InteractionServiceImpl LIZ;

    public static InteractionServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (InteractionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new InteractionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final C1D31 LIZ() {
        return new C1D31() { // from class: X.10wk
            @Override // X.C1D31
            public final boolean LIZ() {
                if (!FeedLargeFontServiceImpl.LJII().LIZLLL()) {
                    return false;
                }
                return C19446310vq.LIZ.LIZ();
            }

            @Override // X.C1D31
            public final C19452210wn LJFF() {
                int i;
                int i2 = C08WY.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            i = 15;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i = 14;
                    }
                } else {
                    i = 13;
                }
                return new C19452210wn(i);
            }

            @Override // X.C1D31
            public final C19452110wm LIZLLL() {
                int i;
                int i2;
                C21620319cc c21620319cc = C21620319cc.LIZIZ;
                FeedFontMode feedFontModeLIZIZ = c21620319cc.LIZIZ();
                int[] iArr = C08WY.LIZ;
                int i3 = iArr[feedFontModeLIZIZ.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            i = 18;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i = 17;
                    }
                } else {
                    i = 16;
                }
                int i4 = iArr[c21620319cc.LIZIZ().ordinal()];
                int i5 = 13;
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            i2 = 15;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i2 = 14;
                    }
                } else {
                    i2 = 13;
                }
                int i6 = iArr[c21620319cc.LIZIZ().ordinal()];
                if (i6 != 1) {
                    if (i6 != 2 && i6 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i5 = 12;
                }
                return new C19452110wm(i, i2, i5);
            }

            @Override // X.C1D31
            public final Integer LJ(Integer num) {
                if (!LIZ()) {
                    return num;
                }
                return C19446310vq.LIZ.LIZJ(num, LargeFontRule.MAX_115);
            }

            @Override // X.C1D31
            public final void LJI(View view, Integer num) {
                if (!LIZ()) {
                    return;
                }
                C19446310vq.LIZ.LIZIZ(view, num, LargeFontRule.MAX_115);
            }

            @Override // X.C1D31
            public final void LIZIZ(View view, Integer num, Integer num2) {
                if (!LIZ()) {
                    return;
                }
                C19446310vq.LIZ.LIZLLL(view, num, num2, LargeFontRule.MAX_115);
            }

            @Override // X.C1D31
            public final void LIZJ(View view, Integer num, Integer num2) {
                if (!LIZ()) {
                    return;
                }
                C19446310vq.LIZ.LJI(view, num, num2, LargeFontRule.MAX_115);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC1383690m0C LIZIZ() {
        return C19446310vq.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC19445010vd LIZJ() {
        return new InterfaceC19445010vd() { // from class: X.10vb
            @Override // X.InterfaceC19445010vd
            public final C19444710va LIZ(FollowUserButton followUserButton, C19446810vv c19446810vv) {
                return new C19444710va(followUserButton, c19446810vv);
            }

            @Override // X.InterfaceC19445010vd
            public final void LIZIZ(int i, boolean z) {
                FollowAndMessageBlock.LJJIFFI(i, null, z);
            }

            @Override // X.InterfaceC19445010vd
            public final FollowAndMessageBlock LIZJ(CustomBgFollowUserBtn followUserBtn, C19446010vn sender, AvatarImageView avatarView) {
                Intrinsics.checkNotNullParameter(followUserBtn, "followUserBtn");
                Intrinsics.checkNotNullParameter(sender, "sender");
                Intrinsics.checkNotNullParameter(avatarView, "avatarView");
                FollowAndMessageBlock followAndMessageBlock = new FollowAndMessageBlock(followUserBtn, sender);
                followAndMessageBlock.y = avatarView;
                followAndMessageBlock.D = "video_favourite_list";
                followAndMessageBlock.LJIJJ("video_play_list");
                followAndMessageBlock.I = true;
                return followAndMessageBlock;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC1384310m1C LIZLLL() {
        return C1384210m12.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC1053450dPY LJ() {
        return C1065490diy.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC1065500diz LJFF() {
        return C1066860dlB.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final IWaterfallInteractionService LJI() {
        return new IWaterfallInteractionService() { // from class: X.03Up
            @Override // com.ss.android.ugc.aweme.interaction.api.waterfall.IWaterfallInteractionService
            public final QUIModule getDiggCommentListModule(int i) {
                return new Story2FeedDiggCommentModule(i);
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.waterfall.IWaterfallInteractionService
            public final QUIModule getInteractionCommentModule(int i) {
                return new Story2FeedInteractionCommentModule(i);
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.waterfall.IWaterfallInteractionService
            public final void buildCommentViewManager(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03Ui
                    public static final ConcurrentHashMap<String, Object> b = new ConcurrentHashMap<>(10);

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        b.clear();
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.interaction.api.waterfall.IWaterfallInteractionService
            public final QUIModule getInteractionDiggModule(Context context, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                return C20288714Kc.LIZ(i, context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC20351914dW tagService() {
        return new InterfaceC20351914dW() { // from class: X.11Au
            @Override // X.InterfaceC20351914dW
            public final String LIZ(TagScene tagScene) {
                if (tagScene == TagScene.RECOMMEND && ABManager.getInstance().getBooleanValue(true, "feed_noise_reduction_social_tag_familiar_recommend", 31744, false)) {
                    return "#FFFFFFFF";
                }
                return null;
            }

            @Override // X.InterfaceC20351914dW
            public final boolean LIZIZ(TagScene tagScene) {
                if (tagScene != TagScene.RECOMMEND) {
                    return false;
                }
                return ABManager.getInstance().getBooleanValue(true, "feed_noise_reduction_social_tag_familiar_recommend", 31744, false);
            }

            @Override // X.InterfaceC20351914dW
            public final String LIZJ(TagScene tagScene) {
                if (tagScene == TagScene.RECOMMEND && ABManager.getInstance().getBooleanValue(true, "feed_noise_reduction_social_tag_familiar_recommend", 31744, false)) {
                    return "#FFFFFFFF";
                }
                return null;
            }
        };
    }
}
