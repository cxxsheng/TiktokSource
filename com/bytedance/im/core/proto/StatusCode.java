package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;

/* loaded from: classes37.dex */
public enum StatusCode implements WireEnum {
    OK(0),
    INVALID_TOKEN(1),
    EXPIRED_TOKEN(100),
    INVALID_TICKET(2),
    CONVERSATION_NOT_FOUND(3),
    INVALID_REQUEST(4),
    INVALID_CMD(5),
    SERVER_ERR(6),
    USER_FORBIDDEN(11),
    DEVICE_NOT_BIND(7),
    MESSAGE_ILLEGAL(8),
    USER_ILLEGAL(9),
    USER_NOT_FRIENDS(10),
    USER_SILENCE(12),
    USER_NOT_IN_GROUP(13),
    USER_BANNED_TO_POST(14),
    INTERNAL_ERROR(LivePhotoEditExperiments.DEFAULT),
    MESSAGE_TARGET_CONVERSATION_NOT_EXIST(15),
    DEGRADATION_ERROR(16),
    RECALL_TIMEOUT(17),
    TOUCH_LIMIT(18),
    CALLBACK_DENY(19),
    BIZ_ERR(20),
    MESSAGE_TOO_LARGE(21),
    MESSAGE_EDIT_REPEATED(22),
    FREQUENCY_LIMIT(23),
    BUSINESS_ERR(24),
    CONV_NOT_EXIST(50),
    CONV_DISSOLVE_DISABLE_VIEW(5001),
    APP_NOT_NORMAL(51),
    MASS_MANAGER_MORE_THAN_LIMIT(52),
    MEMBER_BLOCK(53),
    CONVERSATION_IS_NOT_MUTE(54),
    USERID_MISMATCH_TOKEN(55),
    NOT_FRIEND(56),
    DUPLICATE_APPLY(57),
    NOT_APPLYING(58),
    UPDATE_FREQUENT(59),
    IS_FRIEND(60),
    FRIEND_MORE_THAN_LIMIT(61),
    ADD_SELF_FRIEND_NOT_ALLOW(62),
    FROM_USER_FRIEND_MORE_THAN_LIMIT(63),
    AlREADY_IN_BLACK(64),
    ALREADY_BEEN_REMOVED(65),
    BLACK_MORE_THAN_LIMIT(66),
    ADD_SELF_BLACK_NOT_ALLOW(67),
    ALIAS_TOO_LONG(68),
    ALIAS_ILLEGAL(69),
    USER_NOT_REGISTER(71),
    TRIAL_VERSION_DAU_COUNT_MORE_THAN_LIMIT(72),
    CONVERSATION_MARK_TYPE_MORE_THAN_LIMIT(73),
    ALL_MARK_MESSAGE_READ_EXPIRE(74),
    NON_VIP_BUSINESS_PARTNERS(75),
    MARK_MESSAGE_READ_BEFORE_GROUP_MEMBER_OVER_LIMIT(76),
    RATE_LIMIT_EXCEEDED(77),
    MESSAGE_FREQ(78),
    AUTHENTICATION_FAILED(70),
    PIGEON_NO_PARAM(150),
    PIGEON_SYSTEM(151),
    PIGEON_ILLEGAL(152),
    PIGEON_SIGN(153),
    PIGEON_LOGIN_FAIL(154),
    PIGEON_EXPIRED(155),
    PIGEON_SAAS_NO_AID(156),
    PIGEON_OPENID(157),
    PIGEON_OPEN_FAIL(159),
    PIGEON_GOBIZ_FAIL(BalanceExecutionNormalLow.ID),
    PIGEON_SIGN_EXPIRED(161),
    FLOW_BLOCKED(CameraPositionSearchWaitTime.DEFAULT);

    public static final ProtoAdapter<StatusCode> ADAPTER = new EnumAdapter<StatusCode>() { // from class: com.bytedance.im.core.proto.StatusCode.ProtoAdapter_StatusCode
        @Override // com.squareup.wire.EnumAdapter
        public StatusCode fromValue(int i) {
            return StatusCode.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static StatusCode fromValue(int i) {
        if (i != 100) {
            if (i != 200) {
                if (i != 500) {
                    if (i != 5001) {
                        switch (i) {
                            case 0:
                                return OK;
                            case 1:
                                return INVALID_TOKEN;
                            case 2:
                                return INVALID_TICKET;
                            case 3:
                                return CONVERSATION_NOT_FOUND;
                            case 4:
                                return INVALID_REQUEST;
                            case 5:
                                return INVALID_CMD;
                            case 6:
                                return SERVER_ERR;
                            case 7:
                                return DEVICE_NOT_BIND;
                            case 8:
                                return MESSAGE_ILLEGAL;
                            case 9:
                                return USER_ILLEGAL;
                            case 10:
                                return USER_NOT_FRIENDS;
                            case 11:
                                return USER_FORBIDDEN;
                            case 12:
                                return USER_SILENCE;
                            case 13:
                                return USER_NOT_IN_GROUP;
                            case 14:
                                return USER_BANNED_TO_POST;
                            case 15:
                                return MESSAGE_TARGET_CONVERSATION_NOT_EXIST;
                            case 16:
                                return DEGRADATION_ERROR;
                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                return RECALL_TIMEOUT;
                            case 18:
                                return TOUCH_LIMIT;
                            case 19:
                                return CALLBACK_DENY;
                            case 20:
                                return BIZ_ERR;
                            case 21:
                                return MESSAGE_TOO_LARGE;
                            case MotionEventCompat.AXIS_GAS /* 22 */:
                                return MESSAGE_EDIT_REPEATED;
                            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                return FREQUENCY_LIMIT;
                            case 24:
                                return BUSINESS_ERR;
                            default:
                                switch (i) {
                                    case 50:
                                        return CONV_NOT_EXIST;
                                    case 51:
                                        return APP_NOT_NORMAL;
                                    case 52:
                                        return MASS_MANAGER_MORE_THAN_LIMIT;
                                    case 53:
                                        return MEMBER_BLOCK;
                                    case 54:
                                        return CONVERSATION_IS_NOT_MUTE;
                                    case 55:
                                        return USERID_MISMATCH_TOKEN;
                                    case 56:
                                        return NOT_FRIEND;
                                    case 57:
                                        return DUPLICATE_APPLY;
                                    case 58:
                                        return NOT_APPLYING;
                                    case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                                        return UPDATE_FREQUENT;
                                    case 60:
                                        return IS_FRIEND;
                                    case 61:
                                        return FRIEND_MORE_THAN_LIMIT;
                                    case BaseNotice.CREATOR /* 62 */:
                                        return ADD_SELF_FRIEND_NOT_ALLOW;
                                    case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                                        return FROM_USER_FRIEND_MORE_THAN_LIMIT;
                                    case 64:
                                        return AlREADY_IN_BLACK;
                                    case 65:
                                        return ALREADY_BEEN_REMOVED;
                                    case 66:
                                        return BLACK_MORE_THAN_LIMIT;
                                    case 67:
                                        return ADD_SELF_BLACK_NOT_ALLOW;
                                    case 68:
                                        return ALIAS_TOO_LONG;
                                    case 69:
                                        return ALIAS_ILLEGAL;
                                    case 70:
                                        return AUTHENTICATION_FAILED;
                                    case 71:
                                        return USER_NOT_REGISTER;
                                    case 72:
                                        return TRIAL_VERSION_DAU_COUNT_MORE_THAN_LIMIT;
                                    case 73:
                                        return CONVERSATION_MARK_TYPE_MORE_THAN_LIMIT;
                                    case 74:
                                        return ALL_MARK_MESSAGE_READ_EXPIRE;
                                    case 75:
                                        return NON_VIP_BUSINESS_PARTNERS;
                                    case 76:
                                        return MARK_MESSAGE_READ_BEFORE_GROUP_MEMBER_OVER_LIMIT;
                                    case 77:
                                        return RATE_LIMIT_EXCEEDED;
                                    case 78:
                                        return MESSAGE_FREQ;
                                    default:
                                        switch (i) {
                                            case 150:
                                                return PIGEON_NO_PARAM;
                                            case 151:
                                                return PIGEON_SYSTEM;
                                            case 152:
                                                return PIGEON_ILLEGAL;
                                            case 153:
                                                return PIGEON_SIGN;
                                            case 154:
                                                return PIGEON_LOGIN_FAIL;
                                            case 155:
                                                return PIGEON_EXPIRED;
                                            case 156:
                                                return PIGEON_SAAS_NO_AID;
                                            case 157:
                                                return PIGEON_OPENID;
                                            default:
                                                switch (i) {
                                                    case 159:
                                                        return PIGEON_OPEN_FAIL;
                                                    case BalanceExecutionNormalLow.ID /* 160 */:
                                                        return PIGEON_GOBIZ_FAIL;
                                                    case 161:
                                                        return PIGEON_SIGN_EXPIRED;
                                                    default:
                                                        return null;
                                                }
                                        }
                                }
                        }
                    }
                    return CONV_DISSOLVE_DISABLE_VIEW;
                }
                return INTERNAL_ERROR;
            }
            return FLOW_BLOCKED;
        }
        return EXPIRED_TOKEN;
    }

    StatusCode(int i) {
        this.value = i;
    }
}
