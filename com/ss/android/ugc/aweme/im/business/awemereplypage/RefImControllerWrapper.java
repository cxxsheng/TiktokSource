package com.ss.android.ugc.aweme.im.business.awemereplypage;

import X.AbstractC1733250v60;
import X.C1733240v5z;
import X.InterfaceC1733270v62;
import android.os.Bundle;
import android.text.Editable;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.MentionData;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RefImControllerWrapper implements InterfaceC1733270v62 {
    public static final RefImControllerWrapper LIZ = new RefImControllerWrapper();
    public static final C1733240v5z LIZIZ = new AbstractC1733250v60() { // from class: X.0v5z
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // X.InterfaceC1733270v62
        public final void LIZ(IMContact contact, String messageText, Aweme aweme, IImShareCallback iImShareCallback, Map<String, String> map, boolean z, int i, int i2, Bundle bundle, ITipParams iTipParams, List<String> list) {
            String str;
            RefContent refContentObtain;
            Serializable serializable;
            Object obj;
            Comment comment;
            int i3;
            Integer commentType;
            MentionData mentionData;
            int i4;
            int i5;
            int i6 = i2;
            Intrinsics.checkNotNullParameter(contact, "contact");
            Intrinsics.checkNotNullParameter(messageText, "messageText");
            if (aweme != null && AbstractC1733250v60.LIZIZ(messageText)) {
                SharePackage sharePackageLIZJ = AbstractC1733250v60.LIZJ(aweme, map, bundle);
                if (list != null && !list.isEmpty()) {
                    sharePackageLIZJ.getEventTrackSourceList().addAll(list);
                }
                C1744080vNT.LJI(contact, sharePackageLIZJ, LinkScene.FAST_CHAT);
                if (i == 1) {
                    int i7 = aweme.cfItemType;
                    if (i7 != 1 && i7 != 5) {
                        i5 = 8301;
                    } else {
                        i5 = 8302;
                    }
                    refContentObtain = RefContent.Companion.obtain(aweme, messageText, 10, null, i5);
                } else {
                    String str2 = "";
                    if (map == null || (str = map.get("quote_reply")) == null) {
                        str = "";
                    }
                    switch (str.hashCode()) {
                        case 2019595:
                            if (str.equals("ATME")) {
                                i6 = 9;
                                break;
                            }
                            break;
                        case 2098213:
                            if (str.equals("DIGG")) {
                                i6 = 7;
                                break;
                            }
                            break;
                        case 109400031:
                            if (str.equals("share")) {
                                i6 = 5;
                                break;
                            }
                            break;
                        case 989204668:
                            if (str.equals("recommend")) {
                                i6 = 66;
                                break;
                            }
                            break;
                        case 1668381247:
                            if (str.equals("COMMENT")) {
                                i6 = 8;
                                break;
                            }
                            break;
                    }
                    refContentObtain = RefContent.Companion.obtain(aweme, messageText, i6, null, 8300);
                    if (bundle != null && (i4 = bundle.getInt("ref_type")) > 0) {
                        refContentObtain.setType(i4);
                    }
                    if (bundle != null) {
                        serializable = bundle.getSerializable("mention_data");
                    } else {
                        serializable = null;
                    }
                    if ((serializable instanceof MentionData) && (mentionData = (MentionData) serializable) != null) {
                        SearchableEditText searchableEditText = new SearchableEditText(ActivityStack.getTopActivity(), null);
                        String text = mentionData.getText();
                        if (text == null) {
                            text = "";
                        }
                        RichEditText.LJFF(searchableEditText, text, String.valueOf(mentionData.getId()));
                        Editable text2 = searchableEditText.getText();
                        if (text2 != null) {
                            text2.append((CharSequence) messageText);
                        }
                        refContentObtain.setText(String.valueOf(searchableEditText.getText()));
                        refContentObtain.setRichTextInfos(C1717520ugd.LIZ(mentionData.getConversationId(), searchableEditText.getMentionSpans()));
                        refContentObtain.setRefUid(mentionData.getId());
                    }
                    if (i6 != 12) {
                        if (i6 == 13) {
                            refContentObtain.setType(8300);
                        }
                    } else {
                        refContentObtain.setType(8303);
                    }
                    if (bundle != null) {
                        obj = bundle.get("comment_data");
                    } else {
                        obj = null;
                    }
                    if ((obj instanceof Comment) && (comment = (Comment) obj) != null) {
                        String text3 = comment.getText();
                        if (text3 == null) {
                            text3 = "";
                        }
                        refContentObtain.setCommentContent(text3);
                        String cid = comment.getCid();
                        if (cid != null) {
                            str2 = cid;
                        }
                        refContentObtain.setCommentId(str2);
                        if (comment.getAliasAweme() != null) {
                            i3 = 4;
                        } else if (comment.getEmoji() != null) {
                            i3 = 3;
                        } else if (C1748690vUu.LIZIZ(comment.getImageList())) {
                            i3 = 2;
                        } else {
                            i3 = 1;
                        }
                        refContentObtain.setCommentType(i3);
                        String commentContent = refContentObtain.getCommentContent();
                        if ((commentContent == null || commentContent.length() == 0) && (commentType = refContentObtain.getCommentType()) != null && commentType.intValue() == 1) {
                            refContentObtain.setCommentId(null);
                        }
                    }
                }
                C1754270vdu.LJFF().LJJJJJL(CollectionsKt__CollectionsJVMKt.listOf(contact), messageText, sharePackageLIZJ, refContentObtain, UUID.randomUUID().toString(), iImShareCallback, iTipParams);
            }
        }
    };
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS332S0000000_34.get$arr$(293));

    @Override // X.InterfaceC1733270v62
    public final void LIZ(IMContact contact, String messageText, Aweme aweme, IImShareCallback iImShareCallback, Map<String, String> map, boolean z, int i, int i2, Bundle bundle, ITipParams iTipParams, List<String> list) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        if (z) {
            ((AbstractC1733250v60) LIZJ.getValue()).LIZ(contact, messageText, aweme, iImShareCallback, map, false, i, i2, bundle, iTipParams, list);
        } else {
            LIZIZ.LIZ(contact, messageText, aweme, iImShareCallback, map, false, i, i2, bundle, iTipParams, list);
        }
    }
}
